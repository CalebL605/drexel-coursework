package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;

import agents.calebLiang.MarioTaskSupport.Goal;
import agents.calebLiang.MarioTaskSupport.JumpPlan;
import engine.core.MarioForwardModel;
import engine.core.MarioTimer;
import engine.helper.GameStatus;
import engine.helper.MarioActions;

/** Replays a validated, variable-height jump one game frame per tick. */
public class JumpAction extends ContextTask {
    private final Goal goal;
    private JumpPlan plan;
    private int frame, initialMode, elapsed;
    private boolean airborne;

    protected JumpAction(MarioTaskSupport support, Goal goal) {
        super(support);
        this.goal = goal;
    }

    @Override
    public int run(MarioForwardModel model, MarioTimer timer, boolean[] actions) {
        blackboard.put("activeTask", getClass().getSimpleName());
        if (plan == null) {
            if (model.isMarioOnGround() && !model.mayMarioJump() && elapsed++ < 2) {
                support.brake(actions); // Release JUMP to allow the next takeoff.
                return TASK_EXECUTING;
            }
            plan = support.plan(goal);
            if (plan == null) {
                if (goal == Goal.OBSTACLE && elapsed++ < 24 && model.isMarioOnGround()) {
                    support.retreat(actions); // A tall pipe may need takeoff space.
                    return TASK_EXECUTING;
                }
                return TASK_FAILURE;
            }
            initialMode = model.getMarioMode();
        }
        if (model.getGameStatus() != GameStatus.RUNNING || model.getMarioMode() < initialMode) {
            return TASK_FAILURE;
        }
        if (frame > 0 && !model.isMarioOnGround()) airborne = true;
        if (airborne && model.isMarioOnGround()) {
            support.brake(actions);
            return TASK_SUCCESS;
        }
        if (elapsed++ > 55) return TASK_FAILURE;
        if (frame < plan.frames.size()) {
            boolean[] next = plan.frames.get(frame++);
            System.arraycopy(next, 0, actions, 0, actions.length);
            if (next[MarioActions.RIGHT.getValue()]) blackboard.put("facing", 1);
            else if (next[MarioActions.LEFT.getValue()]) blackboard.put("facing", -1);
        } else {
            // A stomp/power-up pause can change timing; steer toward the predicted landing.
            float dx = plan.landingX - support.x;
            support.move(actions, Math.abs(dx) < 5 ? 0 : (dx > 0 ? 1 : -1), false, false);
        }
        return TASK_EXECUTING;
    }

    @Override
    public void reset() {
        plan = null;
        frame = 0;
        elapsed = 0;
        airborne = false;
    }
}

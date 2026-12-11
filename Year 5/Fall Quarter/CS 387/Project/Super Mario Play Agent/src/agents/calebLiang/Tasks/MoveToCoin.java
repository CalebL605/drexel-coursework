package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;
import agents.calebLiang.MarioTaskSupport.Target;
import engine.core.MarioForwardModel;
import engine.core.MarioTimer;

public final class MoveToCoin extends ContextTask {
    private final JumpAction jump;
    private Target target;
    private int frames, initialCoins;
    private boolean jumping;

    public MoveToCoin(MarioTaskSupport support) {
        super(support);
        jump = new JumpAction(support, MarioTaskSupport.Goal.COIN);
    }

    @Override
    public int run(MarioForwardModel model, MarioTimer timer, boolean[] actions) {
        blackboard.put("activeTask", getClass().getSimpleName());
        if (target == null) {
            target = (Target) blackboard.get("coin");
            if (target == null) return TASK_FAILURE;
            initialCoins = model.getNumCollectedCoins();
        }
        if (++frames > 55 || blackboard.get("enemy") != null) {
            support.ignore(target);
            return TASK_FAILURE;
        }
        if (jumping) {
            int status = jump.run(model, timer, actions);
            if (status == TASK_EXECUTING) return status;
            jump.reset();
            jumping = false;
        }
        if (support.tile((int) (target.x / 16), (int) (target.y / 16)) != target.type
                || model.getNumCollectedCoins() > initialCoins) return TASK_SUCCESS;
        if ((target.y < support.y - support.bodyHeight() || support.holeAhead()) && model.mayMarioJump()) {
            if (support.plan(MarioTaskSupport.Goal.COIN) == null) {
                support.ignore(target);
                return TASK_FAILURE;
            }
            jumping = true;
            return jump.run(model, timer, actions);
        }
        if (model.isMarioOnGround() && !support.groundNear(support.x + 16, support.y, 18)) {
            support.ignore(target);
            return TASK_FAILURE;
        }
        support.move(actions, target.x >= support.x ? 1 : -1, false, false);
        return TASK_EXECUTING;
    }

    @Override
    public void reset() { target = null; frames = 0; jumping = false; jump.reset(); }
}

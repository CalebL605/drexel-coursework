package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;
import engine.core.MarioForwardModel;
import engine.core.MarioTimer;

/** Commit to useful takeoff space instead of reversing direction at the gap threshold. */
public final class RunLeft extends ContextTask {
    private MarioTaskSupport.Target destination;
    private int frames, stationaryFrames;
    private float previousX;

    public RunLeft(MarioTaskSupport support) { super(support); }

    @Override
    public int run(MarioForwardModel model, MarioTimer timer, boolean[] actions) {
        blackboard.put("activeTask", getClass().getSimpleName());
        if (destination == null) {
            destination = new MarioTaskSupport.Target(support.x - 28, support.y, 0);
            blackboard.put("retreatTarget", destination);
            previousX = support.x;
            if (support.holeAhead() && blackboard.get("blockedGap") == null) {
                blackboard.put("blockedGap", new MarioTaskSupport.Target(support.gapStart(), support.y, 0));
            }
        }
        if (!model.isMarioOnGround() || ++frames > 40) return TASK_FAILURE;
        if (support.x <= destination.x + 3) {
            support.brake(actions);
            return Math.abs(support.vx) < 1 ? TASK_SUCCESS : TASK_EXECUTING;
        }
        stationaryFrames = Math.abs(support.x - previousX) < 0.2f ? stationaryFrames + 1 : 0;
        previousX = support.x;
        if (stationaryFrames > 8) return TASK_FAILURE;
        support.retreat(actions);
        return TASK_EXECUTING;
    }

    @Override
    public void reset() {
        destination = null;
        frames = 0;
        stationaryFrames = 0;
        blackboard.put("retreatTarget", null);
    }
}

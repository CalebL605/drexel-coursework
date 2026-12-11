package agents.calebLiang.Tasks;

import engine.core.MarioForwardModel;
import engine.core.MarioTimer;
import engine.helper.MarioActions;
import agents.calebLiang.MarioTaskSupport;

public class RunRight extends Task {
    private final MarioTaskSupport support;

    public RunRight() { support = null; }

    public RunRight(MarioTaskSupport support) { this.support = support; }

    @Override
    public int run(MarioForwardModel model, MarioTimer timer, boolean[] actions) {
        if (support != null) {
            support.getBlackboard().put("activeTask", "RunRight");
            // Do not walk off a ledge when this fallback is reached.
            if (support.holeAhead()) support.brake(actions);
            else support.move(actions, 1, true, model.getMarioCanJumpHigher());
            return TASK_SUCCESS;
        }
        actions[MarioActions.RIGHT.getValue()] = true;
        actions[MarioActions.SPEED.getValue()] = true;
        return TASK_SUCCESS;
    }
}

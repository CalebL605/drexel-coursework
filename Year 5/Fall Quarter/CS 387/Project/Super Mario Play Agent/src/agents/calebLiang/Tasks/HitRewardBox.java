package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;
import agents.calebLiang.MarioTaskSupport.Target;
import engine.core.MarioForwardModel;
import engine.core.MarioTimer;

/** Align under a question-mark box and finish once its bump is confirmed. */
public final class HitRewardBox extends ContextTask {
    private Target target;
    private int frames, jumpFrames, coinsBefore;
    private boolean jumping;

    public HitRewardBox(MarioTaskSupport support) { super(support); }

    @Override
    public int run(MarioForwardModel model, MarioTimer timer, boolean[] actions) {
        blackboard.put("activeTask", getClass().getSimpleName());
        if (target == null) {
            target = (Target) blackboard.get("reward");
            if (target == null || target.type != MarioForwardModel.OBS_QUESTION_BLOCK) return TASK_FAILURE;
            coinsBefore = model.getNumCollectedCoins();
        }
        int tile = support.tile((int) (target.x / 16), (int) ((target.y - 1) / 16));
        boolean bumped = tile != target.type || model.getNumCollectedCoins() > coinsBefore;
        if (bumped) {
            support.ignore(target);
            support.move(actions, 0, false, false);
            return TASK_SUCCESS;
        }
        if (++frames > 65 || blackboard.get("enemy") != null || support.holeAhead()) {
            support.ignore(target);
            return TASK_FAILURE;
        }
        float dx = target.x - support.x;
        int direction = Math.abs(dx) < 3 ? 0 : (dx > 0 ? 1 : -1);
        if (Math.abs(dx) < Math.abs(support.vx) * 2 + 4 && Math.abs(support.vx) > 0.7f) {
            direction = support.vx > 0 ? -1 : 1;
        }
        if (!jumping && Math.abs(dx) < 6 && Math.abs(support.vx) < 1 && model.mayMarioJump()) {
            jumping = true;
        }
        if (jumping && jumpFrames > 12 && model.isMarioOnGround()) {
            support.ignore(target);
            return TASK_FAILURE;
        }
        support.move(actions, direction, false, jumping && jumpFrames++ < 8);
        return TASK_EXECUTING;
    }

    @Override
    public void reset() {
        target = null;
        frames = 0;
        jumpFrames = 0;
        jumping = false;
    }
}

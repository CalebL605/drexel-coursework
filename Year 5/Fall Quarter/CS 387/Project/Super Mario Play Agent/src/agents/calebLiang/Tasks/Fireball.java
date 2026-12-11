package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;
import engine.core.MarioForwardModel;
import engine.core.MarioTimer;

/** SPEED is both run and shoot. Release it between shots to re-arm firing. */
public final class Fireball extends ContextTask {
    private int frames;

    public Fireball(MarioTaskSupport support) { super(support); }

    @Override
    public int run(MarioForwardModel model, MarioTimer timer, boolean[] actions) {
        blackboard.put("activeTask", getClass().getSimpleName());
        if (!support.canFireball()) return frames > 0 ? TASK_SUCCESS : TASK_FAILURE;
        boolean shoot = (frames & 1) == 1;
        // Facing right is necessary; do not rush into a target while shooting.
        MarioTaskSupport.Target enemy = (MarioTaskSupport.Target) blackboard.get("enemy");
        int direction = (Integer) blackboard.get("facing") < 0 || enemy.x - support.x > 45 ? 1 : 0;
        if (support.holeAhead()) direction = 0;
        support.move(actions, direction, shoot, false);
        return ++frames >= 8 ? TASK_SUCCESS : TASK_EXECUTING;
    }

    @Override
    public void reset() { frames = 0; }
}

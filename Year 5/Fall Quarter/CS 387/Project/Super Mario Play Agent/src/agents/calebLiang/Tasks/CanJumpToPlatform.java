package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;

public final class CanJumpToPlatform extends Condition {
    public CanJumpToPlatform(MarioTaskSupport support) { super(support); }

    @Override
    protected boolean check() {
        return support.plan(MarioTaskSupport.Goal.PLATFORM) != null;
    }
}


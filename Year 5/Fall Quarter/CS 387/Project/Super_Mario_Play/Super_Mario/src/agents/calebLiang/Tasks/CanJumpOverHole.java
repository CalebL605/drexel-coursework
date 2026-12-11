package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;

public final class CanJumpOverHole extends Condition {
    public CanJumpOverHole(MarioTaskSupport support) { super(support); }

    @Override
    protected boolean check() {
        return support.plan(MarioTaskSupport.Goal.HOLE) != null;
    }
}


package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;

public final class CanJumpOverEnemy extends Condition {
    public CanJumpOverEnemy(MarioTaskSupport support) { super(support); }

    @Override
    protected boolean check() {
        return blackboard.get("enemy") != null && support.plan(MarioTaskSupport.Goal.EVADE) != null;
    }
}


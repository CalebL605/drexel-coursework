package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;

public final class EnemyAhead extends Condition {
    public EnemyAhead(MarioTaskSupport support) { super(support); }

    @Override
    protected boolean check() {
        return blackboard.get("enemy") != null;
    }
}


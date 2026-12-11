package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;

public final class CanStompEnemy extends Condition {
    public CanStompEnemy(MarioTaskSupport support) { super(support); }

    @Override
    protected boolean check() {
        return support.stompable() && support.plan(MarioTaskSupport.Goal.STOMP) != null;
    }
}


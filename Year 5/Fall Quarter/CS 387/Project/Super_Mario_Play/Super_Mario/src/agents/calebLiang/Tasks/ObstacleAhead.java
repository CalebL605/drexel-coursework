package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;

public final class ObstacleAhead extends Condition {
    public ObstacleAhead(MarioTaskSupport support) { super(support); }

    @Override
    protected boolean check() {
        return support.obstacleAhead();
    }
}


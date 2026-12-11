package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;

public final class HoleAhead extends Condition {
    public HoleAhead(MarioTaskSupport support) { super(support); }

    @Override
    protected boolean check() {
        return support.holeAhead();
    }
}


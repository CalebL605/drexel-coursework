package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;

public final class RewardBoxClaimable extends Condition {
    public RewardBoxClaimable(MarioTaskSupport support) { super(support); }

    @Override
    protected boolean check() {
        return support.findReward() != null;
    }
}


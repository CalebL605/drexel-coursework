package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;

public final class CoinReachable extends Condition {
    public CoinReachable(MarioTaskSupport support) { super(support); }

    @Override
    protected boolean check() {
        MarioTaskSupport.Target coin = support.findCoin();
        return coin != null && ((Math.abs(coin.y - support.y) < 18
                && support.groundNear(coin.x, support.y, 18)) || support.plan(MarioTaskSupport.Goal.COIN) != null);
    }
}


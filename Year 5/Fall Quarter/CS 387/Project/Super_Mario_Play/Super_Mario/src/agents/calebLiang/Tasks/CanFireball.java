package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;

public final class CanFireball extends Condition {
    public CanFireball(MarioTaskSupport support) { super(support); }

    @Override
    protected boolean check() {
        return support.canFireball();
    }
}


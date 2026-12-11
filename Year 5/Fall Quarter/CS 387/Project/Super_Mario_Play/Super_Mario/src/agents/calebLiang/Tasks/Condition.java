package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;

import engine.core.MarioForwardModel;
import engine.core.MarioTimer;

/** Conditions report eligibility and never press controller buttons. */
public abstract class Condition extends ContextTask {
    protected Condition(MarioTaskSupport support) { super(support); }

    protected abstract boolean check();

    @Override
    public final int run(MarioForwardModel model, MarioTimer timer, boolean[] actions) {
        return check() ? TASK_SUCCESS : TASK_FAILURE;
    }
}

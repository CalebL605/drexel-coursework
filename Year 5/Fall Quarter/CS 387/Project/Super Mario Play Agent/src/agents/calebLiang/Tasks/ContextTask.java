package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;
import agents.calebLiang.Blackboard;

/** Leaves share one blackboard for memory and one helper for game calculations. */
public abstract class ContextTask extends Task {
    protected final MarioTaskSupport support;
    protected final Blackboard blackboard;

    protected ContextTask(MarioTaskSupport support) {
        this.support = support;
        this.blackboard = support.getBlackboard();
    }
}

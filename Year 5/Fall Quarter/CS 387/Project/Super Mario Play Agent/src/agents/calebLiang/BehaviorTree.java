package agents.calebLiang;

import agents.calebLiang.Tasks.Task;
import engine.core.MarioForwardModel;
import engine.core.MarioTimer;

public class BehaviorTree {
    private final Task head;
    private final Blackboard blackboard = new Blackboard();
    private final MarioTaskSupport support = new MarioTaskSupport(blackboard);

    public BehaviorTree(String xmlPath) {
        head = BehaviorTreeParser.parse(java.nio.file.Path.of(xmlPath), support);
    }

    public int run(
            MarioForwardModel model,
            MarioTimer timer,
            boolean[] actions) {
        support.update(model, timer);
        return head.run(model, timer, actions);
    }
}

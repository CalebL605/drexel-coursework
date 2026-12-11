package agents.calebLiang.Tasks;

import engine.core.MarioForwardModel;
import engine.core.MarioTimer;
import java.util.List;

public class Sequence extends Composite {
    protected int currentChild;

    public Sequence(List<Task> children) {
        super(children);
        currentChild = 0;
    }

    @Override
    public int run(MarioForwardModel model, MarioTimer timer, boolean[] actions) {
        if (currentChild >= children.size()) {
            currentChild = 0;
            return TASK_SUCCESS;
        }

        int result = children.get(currentChild).run(model, timer, actions);
        if (result == TASK_SUCCESS) {
            children.get(currentChild).reset();
            currentChild++;
            if (currentChild >= children.size()) {
                currentChild = 0;
                return TASK_SUCCESS;
            }
            // Bounded recursion visits the next child this tick; no composite loop.
            return run(model, timer, actions);
        }
        else if (result == TASK_EXECUTING) {
            return TASK_EXECUTING;
        }
        else {
            reset();
            return TASK_FAILURE;
        }
    }

    @Override
    public void reset() {
        currentChild = 0;
        super.reset();
    }
}

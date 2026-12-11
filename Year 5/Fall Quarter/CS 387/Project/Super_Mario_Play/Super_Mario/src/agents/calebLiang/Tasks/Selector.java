package agents.calebLiang.Tasks;

import engine.core.MarioForwardModel;
import engine.core.MarioTimer;
import java.util.List;

public class Selector extends Composite {
    protected int currentChild;

    public Selector(List<Task> children) {
        super(children);
        currentChild = 0;
    }

    @Override
    public int run(MarioForwardModel model, MarioTimer timer, boolean[] actions) {
        if (currentChild >= children.size()) {
            currentChild = 0;
            return TASK_FAILURE;
        }

        int result = children.get(currentChild).run(model, timer, actions);
        if (result == TASK_FAILURE) {
            children.get(currentChild).reset();
            currentChild++;
            if (currentChild >= children.size()) {
                currentChild = 0;
                return TASK_FAILURE;
            }
            // Try the next alternative this tick; a running child keeps its turn.
            return run(model, timer, actions);
        }
        else if (result == TASK_EXECUTING) {
            return TASK_EXECUTING;
        }
        else {
            reset();
            return TASK_SUCCESS;
        }
    }

    @Override
    public void reset() {
        currentChild = 0;
        super.reset();
    }
}

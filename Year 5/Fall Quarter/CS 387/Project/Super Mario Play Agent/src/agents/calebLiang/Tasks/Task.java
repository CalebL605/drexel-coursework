package agents.calebLiang.Tasks;

import engine.core.MarioForwardModel;
import engine.core.MarioTimer;

public abstract class Task {
    public static final int TASK_SUCCESS = 0;
    public static final int TASK_FAILURE = 1;
    public static final int TASK_EXECUTING = 2;

    /** Clear task-local state when a completed branch is entered again. */
    public void reset() {
    }

    public abstract int run(
            MarioForwardModel model,
            MarioTimer timer,
            boolean[] actions);
}

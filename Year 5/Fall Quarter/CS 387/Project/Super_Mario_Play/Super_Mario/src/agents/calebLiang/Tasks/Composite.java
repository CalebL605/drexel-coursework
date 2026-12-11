package agents.calebLiang.Tasks;

import java.util.ArrayList;
import java.util.List;

public abstract class Composite extends Task {
    protected final List<Task> children;

    public Composite(List<Task> children) {
        this.children = new ArrayList<>(children);
    }

    @Override
    public void reset() {
        children.forEach(Task::reset);
    }
}

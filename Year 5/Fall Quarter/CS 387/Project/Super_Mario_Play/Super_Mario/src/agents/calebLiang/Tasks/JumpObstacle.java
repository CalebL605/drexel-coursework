package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;

/** Uses simulated trajectories to select a safe jump and hold duration. */
public final class JumpObstacle extends JumpAction {
    public JumpObstacle(MarioTaskSupport support) { super(support, MarioTaskSupport.Goal.OBSTACLE); }
}


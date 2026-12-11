package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;

/** Uses simulated trajectories to select a safe jump and hold duration. */
public final class JumpToPlatform extends JumpAction {
    public JumpToPlatform(MarioTaskSupport support) { super(support, MarioTaskSupport.Goal.PLATFORM); }
}


package agents.calebLiang.Tasks;

import agents.calebLiang.MarioTaskSupport;

/** Uses simulated trajectories to select a safe jump and hold duration. */
public final class JumpOverEnemy extends JumpAction {
    public JumpOverEnemy(MarioTaskSupport support) { super(support, MarioTaskSupport.Goal.EVADE); }
}


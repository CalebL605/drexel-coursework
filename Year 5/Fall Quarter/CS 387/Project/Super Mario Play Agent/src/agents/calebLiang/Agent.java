package agents.calebLiang;

import engine.core.MarioAgent;
import engine.core.MarioForwardModel;
import engine.core.MarioTimer;
import engine.helper.MarioActions;

public class Agent implements MarioAgent {
    private BehaviorTree behaviorTree;

    @Override
    public void initialize(MarioForwardModel model, MarioTimer timer) {
        // New tree = new task state and blackboard for every game.
        behaviorTree = new BehaviorTree("./src/agents/calebLiang/superMarioBT.xml");
    }

    @Override
    public boolean[] getActions(MarioForwardModel model, MarioTimer timer) {
        boolean[] actions = new boolean[MarioActions.numberOfActions()];
        behaviorTree.run(model, timer, actions);
        return actions;
    }

    @Override
    public String getAgentName() {
        return "CalebLiangAgent";
    }
}

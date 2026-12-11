import util
from iq import State, DEFAULT_STATE
from agent import Agent

def heuristic(state):
    return state.count_pegs() + len(state.get_actions())

def search():
    cmd = util.get_arg(1)
    state_string = util.get_arg(2) or DEFAULT_STATE
    
    state = State(state_string)
    agent = Agent()

    if cmd == 'random':
        states = agent.random_walk(state, 8)
        util.pprint(states)
    elif cmd == "bfs":
        paths_explored = agent.bfs(state)
        print(paths_explored)
    elif cmd == "dfs":
        paths_explored = agent.dfs(state)
        print(paths_explored)
    elif cmd == "a_star":
        paths_explored = agent.a_star(state, heuristic)
        print(paths_explored)

if __name__ == "__main__":
    search()
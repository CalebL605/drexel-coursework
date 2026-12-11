import random
import heapq
import util

class Node:
    def __init__(self, state, parent=None, state_value=0):
        self.state = state
        self.parent = parent
        self.state_value = state_value

        if parent is None: 
            self.depth = 0 
        else:
            self.depth = parent.depth + 1

    def path(self):
        node = self
        path_back = []
        while node is not None:
            path_back.append(node.state)
            node = node.parent
        return list(reversed(path_back))
    
    def __lt__(self, other):
        return self.state_value < other.state_value

class Agent:
    def random_walk(self, state, n):
        current_node = Node(state)

        while n > 1:
            actions = state.get_actions()
            if actions == []:
                break
            
            random_action = random.choice(actions)
            state = state.execute(random_action)
            current_node = Node(state, current_node)

            n -= 1

        return current_node.path()
    
    def _search(self, state, strategy, heuristic=None):
        open_nodes = []
        opened_node_states = set()
        closed_node_states = set()

        initial_node = Node(state)
        if strategy == "a_star":
            initial_node.state_value = heuristic(state)
            heapq.heappush(open_nodes, initial_node)
        else:
            open_nodes.append(initial_node)

        opened_node_states.add(str(state))
        paths_explored = 0

        while open_nodes != []:
            if strategy == "bfs":
                current_node = open_nodes.pop(0)
            elif strategy == "dfs":
                current_node = open_nodes.pop()
            elif strategy == "a_star":
                current_node = heapq.heappop(open_nodes)

            opened_node_states.remove(str(current_node.state))
            paths_explored += 1
            util.pprint(current_node.path())

            if current_node.state.is_goal():
                return paths_explored
            
            closed_node_states.add(str(current_node.state))

            for action in current_node.state.get_actions():
                new_state = current_node.state.execute(action)
                new_node = Node(new_state, current_node)

                if str(new_node.state) in closed_node_states or str(new_node.state) in opened_node_states:
                    continue

                if strategy == "a_star":
                    new_node.state_value = new_node.depth + heuristic(new_state)
                    heapq.heappush(open_nodes, new_node)
                else:
                    open_nodes.append(new_node)
                
                opened_node_states.add(str(new_node.state))

        return -1

    def bfs(self, state):
        return self._search(state, "bfs")

    def dfs(self, state):
        return self._search(state, "dfs")

    def a_star(self, state, heuristic):
        return self._search(state, "a_star", heuristic)
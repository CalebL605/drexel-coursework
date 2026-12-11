import random
import game 

class RandomPlayer(game.Player):
    def __init__(self, character):
        self.character = character

    def choose_action(self, state):
        actions = state.get_actions(self.character)
        return random.choice(actions)
    
class MinimaxPlayer(game.Player):
    def __init__(self, character):
        self.character = character

    def choose_action(self, state):
        actions = state.get_actions(self.character)
        best_action = None
        best_value = float("-inf")
    
        for action in actions:
            new_state = state.execute(action)
            action_value = self.min_value(new_state, 1)

            if action_value > best_value:
                best_value = action_value
                best_action = action
    
        return best_action
    
    def max_value(self, state, depth):
        if state.is_game_over():
            return self.evaluate_state(state, depth)

        v = float("-inf")

        actions = state.get_actions(self.character)
        for action in actions:
            new_state = state.execute(action)
            v = max(v, self.min_value(new_state, depth + 1))

        return v
    
    def min_value(self, state, depth):
        if state.is_game_over():
            return self.evaluate_state(state, depth)

        v = float("inf")

        if self.character == "O":
            opponent = "X"
        else:
            opponent = "O"
            
        actions = state.get_actions(opponent)
        for action in actions:
            new_state = state.execute(action)
            v = min(v, self.max_value(new_state, depth + 1)) 

        return v
    
    def evaluate_state(self, state, depth):
        winner = state.get_winner()

        if winner is None:
            return 0
        elif winner == self.character:
            return 100 - depth
        else:
            return -100 + depth
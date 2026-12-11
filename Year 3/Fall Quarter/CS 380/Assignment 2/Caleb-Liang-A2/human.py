import game

class HumanPlayer(game.Player):
    def __init__(self, character):
        self.character = character
    
    def choose_action(self, state):
        actions = state.get_actions(self.character)
        for i in range(len(actions)):
            print(str(i) + ": " + str(actions[i]))

        choice = input("Please choose an action: ")
        while not choice.isdigit() or int(choice) >= len(actions):
            choice = input("Please choose an action: ")
        
        return actions[int(choice)]
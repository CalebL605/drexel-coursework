import util

class Player:
    def __init__(self, character):
        self.character = character
    
    def choose_action(self, state):
        return


class Game:
    def __init__(self, state, player1, player2):
        self.state = state
        self.player1 = player1
        self.player2 = player2
        
    def play(self):
        states = [self.state]

        while not self.state.is_game_over():
            self.state = self.state.execute(self.player1.choose_action(self.state))
            util.pprint(self.state)
            states.append(self.state)

            if self.state.is_game_over():
                break

            self.state = self.state.execute(self.player2.choose_action(self.state))
            util.pprint(self.state)
            states.append(self.state)
        
        if self.state.get_winner():
            print(self.state.get_winner() + " wins")

        util.pprint(states)
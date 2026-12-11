import util

from connect3 import State
from game import Game
from human import HumanPlayer
from agent import RandomPlayer, MinimaxPlayer


def main():
    player1Type = util.get_arg(1)
    player2Type = util.get_arg(2)

    if player1Type == "human":
        player1 = HumanPlayer("X")
    elif player1Type == "random":
        player1 = RandomPlayer("X")
    elif player1Type == "minimax":
        player1 = MinimaxPlayer("X")

    if player2Type == "human":
        player2 = HumanPlayer("O")
    elif player2Type == "random":
        player2 = RandomPlayer("O")
    elif player2Type == "minimax":
        player2 = MinimaxPlayer("O")

    state = State()
    game = Game(state, player1, player2)
    game.play()

if __name__ == "__main__":
    main()
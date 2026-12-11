import json
import os
import random

from .state import State
from frogger.frog import Frog

class Q_State(State):
    '''Augments the game state with Q-learning information'''

    def __init__(self, string):
        super().__init__(string)

        # key stores the state's key string (see notes in _compute_key())
        self.key = self._compute_key()

    def _compute_key(self):
        '''
        Returns a key used to index this state.

        The key should reduce the entire game state to something much smaller
        that can be used for learning. When implementing a Q table as a
        dictionary, this key is used for accessing the Q values for this
        state within the dictionary.
        '''

        # this simple key uses the 3 object characters above the frog
        # and combines them into a key string
        return ''.join([
            self.get(self.frog_x - 1, self.frog_y - 1) or '_',
            self.get(self.frog_x, self.frog_y - 1) or '_',
            self.get(self.frog_x + 1, self.frog_y - 1) or '_',
        ])

    def reward(self):
        '''Returns a reward value for the state.'''

        if self.at_goal:
            return self.score
        elif self.is_done:
            return -100
        else:
            return 0


class Agent:

    def __init__(self, train=None):

        # train is either a string denoting the name of the saved
        # Q-table file, or None if running without training
        self.train = train

        # q is the dictionary representing the Q-table
        self.q = {}

        # name is the Q-table filename
        # (you likely don't need to use or change this)
        self.name = train or 'q'

        # save previous key and action
        self.previous_state = None

        # path is the path to the Q-table file
        # (you likely don't need to use or change this)
        self.path = os.path.join(os.path.dirname(
            os.path.realpath(__file__)), 'train', self.name + '.json')

        self.load()

    def load(self):
        '''Loads the Q-table from the JSON file'''
        try:
            with open(self.path, 'r') as f:
                self.q = json.load(f)
            if self.train:
                print('Training {}'.format(self.path))
            else:
                print('Loaded {}'.format(self.path))
        except IOError:
            if self.train:
                print('Training {}'.format(self.path))
            else:
                raise Exception('File does not exist: {}'.format(self.path))
        return self

    def save(self):
        '''Saves the Q-table to the JSON file'''
        with open(self.path, 'w') as f:
            json.dump(self.q, f)
        return self

    def choose_action(self, state_string):
        learning_rate = 0.6  # Alpha (α)
        discount_rate = 0.9   # Gamma (γ)
        exploration_rate = 0.1  # Epsilon (ε)

        # 2. S = initial state
        current_state = Q_State(state_string)
        current_state_key = current_state.key

        # 1. Initialize the Q table to some uniform value
        if current_state_key not in self.q:
            self.q[current_state_key] = {action: 0.0 for action in State.ACTIONS}
 
        # 3. A = choose action based on exploration vs. exploitation
        if random.random() < exploration_rate:
            action = random.choice(State.ACTIONS)  # Explore: Choose a random action
        else:
            action = max(self.q[current_state_key], key=self.q[current_state_key].get)  # Exploit: Choose best action

        # 4. Fake execute action A:
        if self.previous_state is not None:
            prev_key, prev_action = self.previous_state
            reward = current_state.reward()

            # 5. Update Q table
            if self.train:
                max_future_q = max(self.q[current_state_key].values())
                q_value = (1 - learning_rate) * self.q[prev_key][prev_action] + learning_rate * (reward + discount_rate * max_future_q)
                
                if q_value > self.q[prev_key][prev_action]:
                    self.q[prev_key][prev_action] = q_value
                
                self.save()

        # Store the current state and action to use in the next update
        self.previous_state = (current_state_key, action)

        return action
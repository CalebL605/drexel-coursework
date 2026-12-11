import os

def train_agent(start_row, screen, steps, train_file):
    """Train the agent with the specified parameters."""
    command = (
        f'python main.py '
        f'--player=agent '
        f'--train={train_file} '
        f'--screen={screen} '
        f'--steps={steps} '
        f'--restart={start_row} '
        f'--output=text'
    )
    
    # Execute the command
    os.system(command)

#Training Regimen
def main():
    screens = ['easy', 'medium', 'hard']
    steps = 500
    train_file = 'q'
    
    for start_row in range(1, 9):
        for screen in screens:
            train_agent(start_row, screen, steps, train_file)

if __name__ == '__main__':
    main()
def get_manhattan_distance(state, goal):
    """Calculates the sum of distances of tiles from their goal positions."""
    distance = 0
    for i in range(9):
        tile = state[i]
        if tile != 0:
            current_idx = i
            goal_idx = goal.index(tile)
            
            # 1D to 2D coordinates
            curr_r, curr_c = divmod(current_idx, 3)
            goal_r, goal_c = divmod(goal_idx, 3)
            
            # Manhattan distance = vertical gap + horizontal gap
            distance += abs(curr_r - goal_r) + abs(curr_c - goal_c)
    return distance

def solve_8_puzzle_astar_simple(initial_state, goal_state):
    initial = tuple(initial_state)
    goal = tuple(goal_state)

    # Frontier is a simple list of [f_score, moves, current_board, path]
    # f_score = moves + manhattan_distance
    frontier = [[get_manhattan_distance(initial, goal), 0, initial, []]]
    visited = {initial: 0}

    while frontier:
        # 1. SORT the list by the f_score (index 0)
        # This makes the "best" path come to the front
        frontier.sort(key=lambda x: x[0])
        
        # 2. POP the best one (smallest f_score)
        f, moves, current, path = frontier.pop(0)

        # Check if we reached the goal
        if current == goal:
            return path + [current]

        # Find the empty space (0)
        blank_idx = current.index(0)
        r, c = divmod(blank_idx, 3)

        # Move Up, Down, Left, Right
        for dr, dc in [(-1, 0), (1, 0), (0, -1), (0, 1)]:
            nr, nc = r + dr, c + dc
            
            if 0 <= nr < 3 and 0 <= nc < 3:
                neighbor_idx = nr * 3 + nc
                
                # Swap tiles
                new_board = list(current)
                new_board[blank_idx], new_board[neighbor_idx] = new_board[neighbor_idx], new_board[blank_idx]
                new_board = tuple(new_board)
                
                new_moves = moves + 1
                
                # If we haven't seen this board OR we found a shorter way to it
                if new_board not in visited or new_moves < visited[new_board]:
                    visited[new_board] = new_moves
                    h = get_manhattan_distance(new_board, goal)
                    # Add to frontier: [f_score, g_score, state, path]
                    frontier.append([new_moves + h, new_moves, new_board, path + [current]])

    return None

def print_grid(state):
    for i in range(0, 9, 3):
        print(state[i:i+3])
    print("---")

# --- User Input with Error Checking ---
print("Enter 9 numbers (0-8) separated by spaces.")
try:
    start_in = [int(x) for x in input("Initial: ").split()]
    goal_in = [int(x) for x in input("Goal: ").split()]

    if len(start_in) != 9 or len(goal_in) != 9:
        print("Error: You must enter exactly 9 numbers!")
    else:
        result = solve_8_puzzle_astar_simple(start_in, goal_in)
        if result:
            print(f"\nSolved in {len(result)-1} moves!")
            for step in result:
                print_grid(step)
        else:
            print("No solution found.")
except ValueError:
    print("Error: Please enter numbers only.")








from collections import deque

def solve_8_puzzle(initial_state, goal_state, method='bfs'):
    # We represent the board as a tuple because it's "hashable" 
    # (meaning we can store it in our 'visited' set)
    start_node = tuple(initial_state)
    goal_node = tuple(goal_state)
    
    current = deque([(start_node, [])]) #stores the current board and the path
    visited = {start_node} # track of boards already seen.
    
    while current:
        # Pick the next state to explore based on the method
        current_state, path = current.popleft() if method.lower() == 'bfs' else current.pop()
        
        # Check if we reached the goal!
        if current_state == goal_node:
            return path + [current_state]
        
        # 1. Find where the empty space (0) is
        blank_index = current_state.index(0)
        row, col = divmod(blank_index, 3)
        
        # 2. Define possible moves (Up, Down, Left, Right)
        moves = []
        if row > 0: moves.append(-3) # Up
        if row < 2: moves.append(3)  # Down
        if col > 0: moves.append(-1) # Left
        if col < 2: moves.append(1)  # Right
        
        for move in moves:
            new_blank_index = blank_index + move
            
            # Create a new state by swapping the 0 with the neighbor
            new_state_list = list(current_state)
            new_state_list[blank_index], new_state_list[new_blank_index] = \
                new_state_list[new_blank_index], new_state_list[blank_index]
            
            new_state = tuple(new_state_list)
            
            # If we haven't seen this board setup before, add it to the list to explore
            if new_state not in visited:
                visited.add(new_state)
                current.append((new_state, path + [current_state]))
                
    return None # No solution found

def print_board(state):
    for i in range(0, 9, 3):
        print(state[i:i+3])
    print("---")

# --- Example Usage ---
# 0 represents the empty tile
initial = [1, 2, 3, 
           4, 0, 5, 
           7, 8, 6]

goal = [1, 2, 3, 
        8, 5, 6, 
        7, 4, 0]

algorithm = "dfs" # Change to 'dfs' for Depth-First Search
result = solve_8_puzzle(initial, goal, algorithm)

if result:
    print(f"Success! Found a solution in {len(result) - 1} moves using {algorithm.upper()}:")
    for step in result:
        print_board(step)
else:
    print("No solution possible.")
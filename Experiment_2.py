from collections import deque
from math import gcd

def solve_water_jug_bfs(m, n, d):
    if d > max(m, n) or d % gcd(m, n) != 0:
        return None

    queue = deque([(0, 0, [])])
    visited = set([(0, 0)])

    while queue:
        x, y, path = queue.popleft()
        current_path = path + [(x, y)]

        if x == d or y == d:
            return current_path

        rules = [
            (m, y), (x, n), # Fill
            (0, y), (x, 0), # Empty
            (x - min(x, n - y), y + min(x, n - y)), # Pour 1 to 2
            (x + min(y, m - x), y - min(y, m - x))  # Pour 2 to 1
        ]

        for state in rules:
            if state not in visited:
                visited.add(state)
                queue.append((state[0], state[1], current_path))
    return None

m = int(input("Enter capacity of Jug 1: "))
n = int(input("Enter capacity of Jug 2: "))
y = int(input("Enter target amount: "))

solution = solve_water_jug_bfs(m, n, y)

if solution:
    print("BFS Path to reach goal:")
    for step in solution:
        print(step)
else:
    print("No solution possible.")

def solve_water_jug_dfs(m, n, d):

    if d > max(m, n) or d % gcd(m, n) != 0:
        return None

    # Stack stores (x, y, path) - LIFO
    stack = [(0, 0, [])]
    visited = set([(0, 0)])

    while stack:
        x, y, path = stack.pop()
        current_path = path + [(x, y)]

        if x == d or y == d:
            return current_path

        rules = [
            (m, y), (x, n), # Fill
            (0, y), (x, 0), # Empty
            (x - min(x, n - y), y + min(x, n - y)), # Pour 1 to 2
            (x + min(y, m - x), y - min(y, m - x))  # Pour 2 to 1
        ]

        for state in rules:
            if state not in visited:
                visited.add(state)
                stack.append((state[0], state[1], current_path))
    return None

m_dfs = int(input("Enter capacity of Jug 1: "))
n_dfs = int(input("Enter capacity of Jug 2: "))
y_dfs = int(input("Enter target amount: "))

solution = solve_water_jug_dfs(m_dfs, n_dfs, y_dfs)

if solution:
    print("DFS Path to reach y_dfs:")
    for step in solution:
        print(step)
else:
    print("No solution possible.")
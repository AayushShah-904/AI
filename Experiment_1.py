from collections import deque

def bfs(graph, start, goal):
    visited = set()
    queue = deque([[start]]) # Queue stores full paths

    if start == goal: return [start]

    while queue:
        path = queue.popleft() # Get the OLDEST path (BFS)
        node = path[-1]        # Look at the last node in that path

        if node not in visited:
            for neighbor in graph.get(node, []):
                new_path = list(path) + [neighbor]
                queue.append(new_path)
                if neighbor == goal:
                    return new_path
            visited.add(node)
    return None

def dfs(graph, start, goal, visited=None, path=None):
    if visited is None: visited = set()
    if path is None: path = [start]

    if start == goal: return path

    visited.add(start)

    for neighbor in graph.get(start, []):
        if neighbor not in visited:
            # Recursive call: Dives into the first neighbor found
            result = dfs(graph, neighbor, goal, visited, path + [neighbor])
            if result: return result
    return None

# --- Example Graph ---
graph = {
    'A': ['B', 'C'],
    'B': ['D', 'E'],
    'C': ['F'],
    'D': [],
    'E': ['F'],
    'F': ['G'],
    'G': []
}

s = input("Enter the source node (S): ").upper()
g = input("Enter the goal node (G): ").upper()

# Execution
bfs_path = bfs(graph, s, g)
dfs_path = dfs(graph, s, g)

print(f"\nBFS Path: {bfs_path}")
print(f"DFS Path: {dfs_path}")

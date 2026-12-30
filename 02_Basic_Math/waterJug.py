def waterJug(cap_a, cap_b, target):
    stack = [(0, 0)]
    visited = []
    while stack:
        a, b = stack.pop()
        if (a, b) not in visited:
            visited.append((a, b))
        if a == target or b == target:
            return a, b
            break
        states = [
            (cap_a, b),
            (a, cap_b),
            (0, b),
            (a, 0),
            (a - min(a, cap_b - b), b + min(a, cap_b - b)),
            (a + min(b, cap_a - a), b - min(b, cap_a - a)),
        ]
        for state in states:
            if state not in visited:
                stack.append(state)


waterJug(3, 4, 2)

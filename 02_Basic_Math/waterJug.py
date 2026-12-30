class Solution:
    def canMeasureWater(self, x: int, y: int, target: int) -> bool:
        stack = [(0, 0)]
        visited = []

        while stack:
            a, b = stack.pop()

            if (a, b) not in visited:
                visited.append((a, b))

                if a == target or b == target or a + b == target:
                    return True

                states = [
                    (x, b),
                    (a, y),
                    (0, b),
                    (a, 0),
                    (a - min(a, y - b), b + min(a, y - b)),
                    (a + min(b, x - a), b - min(b, x - a)),
                ]

                for state in states:
                    if state not in visited:
                        stack.append(state)

        return False
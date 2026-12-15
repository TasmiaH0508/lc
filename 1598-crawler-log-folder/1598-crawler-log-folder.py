class Solution:
    def minOperations(self, logs: list[str]) -> int:
        depth = 0
        for log in logs:
            if log == '../':
                depth -= 1
                depth = max(0, depth)
            elif log != './':
                depth += 1
        return depth
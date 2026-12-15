class Solution:
    def calPoints(self, operations: list[str]) -> int:
        scores = []
        for op in operations:
            if op == 'C':
                scores.pop()
            elif op == 'D':
                prev = scores[-1]
                scores.append(prev * 2)
            elif op == '+':
                sum_score = scores[-2] + scores[-1]
                scores.append(sum_score)
            else:
                scores.append(int(op))
        return sum(scores)
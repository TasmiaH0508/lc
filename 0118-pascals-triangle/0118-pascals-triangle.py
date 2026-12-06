class Solution:
    def generate(self, numRows: int) -> list[list[int]]:
        res = []

        res.append([1])
        res.append([1, 1])

        if numRows <= 2:
            return res[:numRows]

        for _ in range(3, numRows + 1):
            prev_row = res[-1]
            curr_row = [1]
            for j in range(0, len(prev_row) - 1):
                curr_val = sum(prev_row[j:j + 2])
                curr_row.append(curr_val)
            curr_row.append(1) 
            res.append(curr_row)
        return res
class Solution(object):
    def arrangeCoins(self, n):
        """
        :type n: int
        :rtype: int
        """
        num_row = 1
        while n >= num_row:
            if n == num_row:
                return n

            n -= num_row
            num_row += 1
        return num_row - 1
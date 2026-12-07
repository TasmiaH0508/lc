class Solution:
    def maxDifference(self, s: str) -> int:
        freq_map = dict()
        for c in s:
            curr_freq = 0 if c not in freq_map else freq_map[c]
            freq_map[c] = curr_freq + 1

        max_odd_freq = 0
        min_even_freq = float('inf')
        for key in freq_map:
            freq = freq_map[key]
            if freq % 2 == 0:
                min_even_freq = min(min_even_freq, freq)
            else:
                max_odd_freq = max(max_odd_freq, freq)
        return max_odd_freq - min_even_freq
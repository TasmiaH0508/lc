class Solution(object):
    def kthDistinct(self, arr, k):
        """
        :type arr: List[str]
        :type k: int
        :rtype: str
        """
        str_freq = dict()
        for a in arr:
            freq = 0 if a not in str_freq else str_freq[a]
            str_freq[a] = freq + 1

        unique_ptr = 1
        for a in arr:
            freq = str_freq[a]

            if freq == 1 and unique_ptr == k:
                return a
            elif freq == 1:
                unique_ptr += 1
        
        return ""
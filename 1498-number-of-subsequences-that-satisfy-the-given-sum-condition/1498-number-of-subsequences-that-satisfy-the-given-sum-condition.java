class Solution {
    public int numSubseq(int[] nums, int target) {
        Arrays.sort(nums);
        long[] pows = new long[nums.length + 1];
        pows[0] = 1;
        long mod = 1_000_000_007;
        for (int i = 1; i < pows.length; i++) {
            pows[i] = (2 * pows[i - 1]) % mod;
        }

        long res = 0;
        int low = 0;
        int high = nums.length - 1;
        while (low < high) {
            if (nums[low] + nums[high] > target) {
                high--;
                continue;
            }

            res = (res + pows[high - low]) % mod;
            res = (res - 1) % mod;
            low++;
        }

        int posValidSingleSubseq = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] * 2 <= target) {
                posValidSingleSubseq = i;
            }
        }

        res = (res + posValidSingleSubseq + 1) % mod;
        return (int) res;
    }
}
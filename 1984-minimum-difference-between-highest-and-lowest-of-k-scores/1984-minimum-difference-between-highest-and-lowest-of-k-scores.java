class Solution {
    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int minDiff = Integer.MAX_VALUE;
        for (int i = k; i <= nums.length; i++) {
            int max = nums[i - 1];
            int min = nums[i - k];
            int currDiff = max - min;
            minDiff = Math.min(currDiff, minDiff);
        }

        if (minDiff == Integer.MAX_VALUE) {
            minDiff = 0;
        }

        return minDiff;
    }
}
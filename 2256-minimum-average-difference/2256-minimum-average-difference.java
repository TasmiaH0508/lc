class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0;
        for (int i : nums) {
            totalSum += i;
        }

        long currSum = 0;
        long res = Long.MAX_VALUE;
        int resIndex = 0;
        for (int i = 0; i < nums.length; i++) {
            currSum += nums[i];
            int elemsCurr = i + 1;
            long firstAve = currSum / (long) elemsCurr;
            long secondAve = 0;
            if (nums.length - elemsCurr > 0) {
                secondAve = (totalSum - currSum) / (long) (nums.length - elemsCurr);
            }
            long currRes = Math.abs(firstAve - secondAve);
            if (currRes < res) {
                res = currRes;
                resIndex = i;
            }
        }
        return resIndex;
    }
}
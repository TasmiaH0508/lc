class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0;
        for (int i : nums) {
            totalSum += i;
        }

        long currSum = 0;
        int res = Integer.MAX_VALUE;
        int resIndex = 0;
        for (int i = 0; i < nums.length; i++) {
            currSum += (long) nums[i];
            int elemsCurr = i + 1;
            int firstAve = (int)(currSum / (long) elemsCurr);
            int secondAve = 0;
            if (nums.length - elemsCurr > 0) {
                secondAve = (int)((totalSum - currSum) / (long) (nums.length - elemsCurr));
            }
            int currRes = Math.abs(firstAve - secondAve);
            if (currRes < res) {
                res = currRes;
                resIndex = i;
            }
        }
        return resIndex;
    }
}
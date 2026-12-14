class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] res = new int[nums.length];
        int posPtr = 0;
        int negPtr = 1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < 0) {
                res[negPtr] = nums[i];
                negPtr += 2;
            } else {
                res[posPtr] = nums[i];
                posPtr += 2;
            }
        }
        return res;
    }
}
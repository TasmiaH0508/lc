class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        while (low < high) {
            int left = nums[low];
            int right = nums[high];

            if (left % 2 == 0) {
                if (right % 2 == 1) {
                    high--;
                }
                low++;
            } else {
                if (right % 2 == 0) {
                    nums[low] = right;
                    nums[high] = left;
                    low++;
                }
                high--;
            }
        }
        return nums;
    } 
}
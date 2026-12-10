class Solution {
    public int[] applyOperations(int[] nums) {
        int numZeros = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                numZeros++;
                continue;
            }

            if (i < nums.length - 1 && nums[i] == nums[i + 1]) {
                nums[i] *= 2;
                nums[i + 1] = 0;
            }

            nums[i - numZeros] = nums[i];
            if (numZeros > 0) {
                nums[i] = 0;
            }
        }
        return nums;
    }

    public static void main(String[] args) {
        int[] arr = new int[]{1, 1, 2, 3};
        new Solution().applyOperations(arr);
        for (int a : arr) {
            System.out.println(a);
        }
    }
}
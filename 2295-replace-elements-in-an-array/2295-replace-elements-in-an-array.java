class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> numToIndex = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            numToIndex.put(nums[i], i);
        }

        for (int[] operation : operations) {
            int lookFor = operation[0];
            int replaceWith = operation[1];
            int currIndex = numToIndex.get(lookFor);
            nums[currIndex] = replaceWith;
            numToIndex.remove(lookFor);
            numToIndex.put(replaceWith, currIndex);
        }
        return nums;
    }
}
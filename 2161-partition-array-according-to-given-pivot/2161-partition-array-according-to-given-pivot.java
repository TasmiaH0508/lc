class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int numsLessThanPivot = 0;
        int pivotFreq = 0;
        for (int n : nums) {
            if (n < pivot) {
                numsLessThanPivot++;
            } else if (n == pivot) {
                pivotFreq++;
            }
        }

        int lessPtr = 0; 
        int lessCount = 0;
        int pivotPtr = numsLessThanPivot;
        int pivotCount = 0;
        int morePtr = pivotPtr + pivotFreq;
        int moreCount = 0;
        int[] res = new int[nums.length];
        for (int n : nums) {
            if (n < pivot) {
                res[lessPtr + lessCount] = n;
                lessCount++;
            } else if (n == pivot) {
                res[pivotPtr + pivotCount] = n;
                pivotCount++;
            } else {
                res[morePtr + moreCount] = n;
                moreCount++;
            }
        }
        return res;
    }
}
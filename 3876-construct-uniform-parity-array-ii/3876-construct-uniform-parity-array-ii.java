class Solution {
    public boolean uniformArray(int[] nums1) {
        int smallestOddNumber = Integer.MAX_VALUE;
        for (int num : nums1) {
            if (num % 2 == 1) {
                smallestOddNumber = Math.min(smallestOddNumber, num);
            }
        }

        boolean isAllOddPossible = true;
        for (int num : nums1) {
            boolean isEven = num % 2 == 0;
            boolean isSmallerThanSmallestOdd = num < smallestOddNumber;
            if (isEven && isSmallerThanSmallestOdd) {
                isAllOddPossible = false;
                break;
            }
        }

        boolean isAllEvenPossible = true;
        for (int num : nums1) {
            boolean isOdd = num % 2 == 1;
            boolean isSmallerThanSmallestOdd = num <= smallestOddNumber;
            if (isOdd && isSmallerThanSmallestOdd) {
                isAllEvenPossible = false;
                break;
            }
        }

        return isAllEvenPossible || isAllOddPossible;
    }
}
class Solution {
    public boolean validPalindrome(String s) {
        char[] arr = s.toCharArray();
        int low = 0;
        int high = arr.length - 1;
        return this.isValidPalindrome(arr, low, high, false);
    }

    public boolean isValidPalindrome(char[] arr, int low, int high, boolean isDeleted) {
        if (low >= high) {
            return true;
        }

        if (arr[low] == arr[high]) {
            return this.isValidPalindrome(arr, low + 1, high - 1, isDeleted);
        } else {
            if (isDeleted) {
                return false;
            }
            boolean isValidIfLowDeleted = this.isValidPalindrome(arr, low + 1, high, true);
            boolean isValidIfHighDeleted = this.isValidPalindrome(arr, low, high - 1, true);
            return isValidIfLowDeleted || isValidIfHighDeleted;
        }
    }
}
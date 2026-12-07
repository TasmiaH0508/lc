class Solution {
    public boolean validPalindrome(String s) {
        int low = 0;
        int high = s.length() - 1;
        while (low <= high) {
            if (s.charAt(low) == s.charAt(high)) {
                low++;
                high--;
            } else {
                boolean isValidIfLowDeleted = this.isPalindrome(s, low + 1, high);
                boolean isValidIfHighDeleted = this.isPalindrome(s, low, high - 1);
                return isValidIfLowDeleted || isValidIfHighDeleted;
            }
        }
        return true;
    }

    public boolean isPalindrome(String s, int low, int high) {
        while (low <= high) {
            if (s.charAt(high) != s.charAt(low)) {
                return false;
            }

            low++;
            high--;
        }
        return true;
    }
}
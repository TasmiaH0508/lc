class Solution {
    public String firstPalindrome(String[] words) {
        for (String word : words) {
            int low = 0;
            int high = word.length() - 1;
            boolean isPalindrome = true;
            while (low <= high && isPalindrome) {
                if (word.charAt(low) != word.charAt(high)) {
                    isPalindrome = false;
                } else {
                    low++;
                    high--;
                }
            }

            if (isPalindrome) {
                return word;
            }
        }
        return "";
    }
}
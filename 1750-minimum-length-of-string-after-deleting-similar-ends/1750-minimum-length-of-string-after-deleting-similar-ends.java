class Solution {
    public int minimumLength(String s) {
        int low = 0;
        int high = s.length() - 1;
        while (low < high && s.charAt(low) == s.charAt(high)) {
            char ref = s.charAt(low);

            int currLow = low;
            int currHigh = high;
            while (low < currHigh && s.charAt(low) == ref) {
                low++;
            }

            if (low == currHigh) {
                return 0;
            }

            while (high > currLow && s.charAt(high) == ref) {
                high--;
            }
        }
        return high - low + 1;
    }
}
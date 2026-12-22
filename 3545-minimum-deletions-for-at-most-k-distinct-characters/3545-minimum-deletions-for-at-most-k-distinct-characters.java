class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int numDistinctChars = 0;
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            if (freq[curr - 'a'] == 0) {
                numDistinctChars++;
            }
            freq[curr - 'a']++;
        }

        Arrays.sort(freq);
        int numToDelete = numDistinctChars - k;
        int numDeleted = 0;
        int res = 0;
        for (int f : freq) {
            if (f != 0 && numDeleted < numToDelete) {
                numDeleted++;
                res += f;
            }
        }
        return res;
    }
}
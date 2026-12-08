class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb = new StringBuilder();
        int minLen = Math.min(word1.length(), word2.length());
        for (int i = 0; i < minLen; i++) {
            sb.append(word1.charAt(i));
            sb.append(word2.charAt(i));
        }

        String longerString = word1;
        if (word2.length() > word1.length()) {
            longerString = word2;
        }

        for (int i = minLen; i < longerString.length(); i++) {
            sb.append(longerString.charAt(i));
        }

        return sb.toString();
    }
}
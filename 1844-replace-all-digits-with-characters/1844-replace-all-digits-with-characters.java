class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            if (i % 2 != 0) {
                int diff = s.charAt(i) - '0';
                curr = (char) (diff + s.charAt(i - 1));
            }
            sb.append(curr);
        }
        return sb.toString();
    }
}
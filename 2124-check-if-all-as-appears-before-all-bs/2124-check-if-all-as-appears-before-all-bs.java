class Solution {
    public boolean checkString(String s) {
        char[] arr = s.toCharArray();
        for (int i = 1; i < arr.length; i++) {
            int diff = arr[i] - arr[i - 1];
            if (diff < 0) {
                return false;
            }
        }
        return true;
    }
}
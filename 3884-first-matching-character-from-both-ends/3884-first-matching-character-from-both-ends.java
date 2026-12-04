class Solution {
    public int firstMatchingIndex(String s) {
        char[] arr = s.toCharArray();
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            if (arr[low] == arr[high]) {
                return low;
            }
            low++;
            high--;
        }
        return -1;
    }
}
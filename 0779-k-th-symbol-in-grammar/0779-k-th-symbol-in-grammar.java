class Solution {
    public int kthGrammar(int n, int k) {
        int[] range = new int[]{1, Math.powExact(2, n - 1)};
        int curr = 0;
        for (int i = 2; i <= n; i++) {
            int mid = (range[0] + range[1]) / 2;

            if (k > mid) {
                curr = curr == 0 ? 1 : 0;
                range[0] = mid + 1;
            } else {
                range[1] = mid;
            }
        }
        return curr;
    }
}
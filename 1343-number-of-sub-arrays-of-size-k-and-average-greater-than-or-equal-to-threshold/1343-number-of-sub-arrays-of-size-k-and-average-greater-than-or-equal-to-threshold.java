class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int minSum = k * threshold;
        int currSum = 0;
        for (int i = 0; i < k; i++) {
            currSum += arr[i];
        }

        int res = 0;
        if (currSum >= minSum) {
            res++;
        }

        for (int i = k; i < arr.length; i++) {
            currSum += arr[i];
            currSum -= arr[i - k];

            if (currSum >= minSum) {
                res++;
            }
        }
        return res;
    }
}
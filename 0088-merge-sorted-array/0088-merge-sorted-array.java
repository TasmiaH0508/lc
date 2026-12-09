class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        if (n == 0) {
            return;
        }

        int[] vals = new int[m + n];
        int[] freq = new int[m + n];
        int ptr = -1;
        int ptr1 = 0;
        int ptr2 = 0;
        for (int i = 0; i < m + n; i++) {
            int smallerVal = nums1[ptr1];
            boolean isIncrementPtr2 = (ptr2 < nums2.length) && (nums1[ptr1] > nums2[ptr2] || ptr1 >= m);
            if (isIncrementPtr2) {
                smallerVal = nums2[ptr2];
                ptr2++;
            } else {
                ptr1++;
            }

            if (ptr == -1 || vals[ptr] != smallerVal) {
                ptr++;
                vals[ptr] = smallerVal;
            }
            freq[ptr]++;
        }

        ptr = 0;
        for (int i = 0; i < nums1.length; i++) {
            int currFreq = freq[ptr];
            if (currFreq == 0) {
                ptr++;
            }

            nums1[i] = vals[ptr];
            freq[ptr]--;
        }
    }
}
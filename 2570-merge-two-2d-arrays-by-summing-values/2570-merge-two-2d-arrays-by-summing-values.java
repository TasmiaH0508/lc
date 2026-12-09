class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        int ptr1 = 0;
        int ptr2 = 0;
        List<int[]> ll = new LinkedList<>();
        while (ptr1 < nums1.length && ptr2 < nums2.length) {
            int id1 = nums1[ptr1][0];
            int id2 = nums2[ptr2][0];

            if (id1 == id2) {
                int sum = nums1[ptr1][1] + nums2[ptr2][1];
                ll.add(new int[]{id1, sum});
                ptr1++;
                ptr2++;
            } else if (id1 < id2) {
                ll.add(nums1[ptr1]);
                ptr1++;
            } else {
                ll.add(nums2[ptr2]);
                ptr2++;
            }
        }
        
        for (int i = ptr1; i < nums1.length; i++) {
            ll.add(nums1[i]);
        }

        for (int i = ptr2; i < nums2.length; i++) {
            ll.add(nums2[i]);
        }

        int[][] res = new int[ll.size()][2];
        int ptr = 0;
        for (int[] arr : ll) {
            res[ptr] = arr;
            ptr++;
        }
        return res;
    }
}
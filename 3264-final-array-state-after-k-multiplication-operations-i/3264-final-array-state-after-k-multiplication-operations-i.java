class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        Comparator<int[]> c = (a, b) -> a[0] == b[0]? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]);
        Queue<int[]> pq = new PriorityQueue<>(c);
        for (int i = 0; i < nums.length; i++) {
            pq.add(new int[]{nums[i], i});
        }

        for (int i = 0; i < k; i++) {
            int[] minArr = pq.poll();
            int index = minArr[1];

            nums[index] *= multiplier;
            minArr[0] *= multiplier;
            pq.add(minArr);
        }
        return nums;
    }
}
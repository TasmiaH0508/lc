class Solution {
    public int lastStoneWeight(int[] stones) {
        Comparator<Integer> c = (a, b) -> Integer.compare(-a, -b);
        Queue<Integer> pq = new PriorityQueue<>(c);
        for (int stone : stones) {
            pq.add(stone);
        }

        while (pq.size() > 1) {
            int stone1 = pq.poll();
            int stone2 = pq.poll();

            if (stone1 == stone2) {
                continue;
            }

            int newWeight = Math.abs(stone1 - stone2);
            pq.add(newWeight);
        }

        int res = 0;
        if (pq.size() > 0) {
            res = pq.poll();
        }
        return res;
    }
}
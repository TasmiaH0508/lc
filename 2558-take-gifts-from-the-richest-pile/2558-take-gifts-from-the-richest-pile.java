class Solution {
    public long pickGifts(int[] gifts, int k) {
        Comparator<Integer> c = (a, b) -> Integer.compare(-a, -b);
        Queue<Integer> pq = new PriorityQueue<>(c);
        for (int gift : gifts) {
            pq.add(gift);
        }

        for (int i = 0; i < k; i++) {
            int curr = pq.poll();
            int newGift = (int) Math.sqrt(curr);
            pq.add(newGift);
        }

        long res = 0;
        while (!pq.isEmpty()) {
            res += pq.poll();
        }
        return res;
    }
}
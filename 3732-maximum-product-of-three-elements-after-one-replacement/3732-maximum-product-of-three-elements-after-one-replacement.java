class Solution {
    public long maxProduct(int[] nums) {
        Comparator<Integer> c = (a, b) -> Integer.compare(Math.abs(a), Math.abs(b));
        Queue<Integer> pq = new PriorityQueue<>(c);
        for (int n : nums) {
            int min = Integer.MIN_VALUE;
            if (pq.size() == 2) {
                min = pq.peek();
            }

            int curr = Math.abs(n);
            if (curr > min) {
                pq.add(curr);
            }

            if (pq.size() > 2) {
                pq.poll();
            }
        } 
        
        long res = 1;
        while (!pq.isEmpty()) {
            res *= pq.poll();
        }

        if (res <= 0) {
            res *= -100000;
        } else {
            res *= 100000;
        }
        return res;
    }
}
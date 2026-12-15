class Solution {
    public int[] finalPrices(int[] prices) {
        Stack<Integer> stack = new Stack<>();
        for (int i = prices.length - 1; i >= 0; i--) {
            int discount = -1;
            while (!stack.empty()) {
                int prev = stack.peek();
                if (prev <= prices[i]) {
                    discount = prev;
                    break;
                } else {
                    stack.pop();
                }
            }

            stack.push(prices[i]);

            if (discount != -1) {
                prices[i] -= discount;
            }
        } 
        return prices;
    }
}
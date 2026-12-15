class Solution {
    public String makeGood(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            char prev = curr;
            if (!stack.empty()) {
                prev = stack.peek();
            }

            int diff = Math.abs(curr - prev);
            if (diff == 32) {
                stack.pop();
            } else {
                stack.push(curr);
            }
        }

        StringBuilder sb = new StringBuilder();
        while (!stack.empty()) {
            sb.append(stack.pop());
        }

        String res = sb.reverse().toString();
        return res;
    }
}
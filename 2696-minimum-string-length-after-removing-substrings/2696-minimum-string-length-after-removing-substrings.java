class Solution {
    public int minLength(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            char prev = 'Z';
            if (!stack.empty()) {
                prev = stack.peek();
            }

            if ((prev == 'A' && curr == 'B') || (prev == 'C' && curr == 'D')) {
                stack.pop();
            } else {
                stack.push(curr);
            }
        }
        return stack.size();
    }
}
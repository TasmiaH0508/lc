class Solution {
    public String clearDigits(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            boolean isDigit = curr - '0' < 10;
            if (isDigit && !stack.empty()) {
                stack.pop();
            } else if (!isDigit) {
                stack.push(curr);
            }
        }

        StringBuilder sb = new StringBuilder();
        while (!stack.empty()) {
            sb.append(stack.pop());
        }
        return sb.reverse().toString();
    }
}
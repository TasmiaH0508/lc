class Solution {
    public String removeDuplicates(String s, int k) {
        Stack<int[]> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            int[] prevArr = new int[]{-1, 1};
            if (!stack.empty()) {
                prevArr = stack.peek();
            }

            int[] currArr = new int[]{s.charAt(i) - 'a', 1};
            boolean isSameCharacter = prevArr[0] == currArr[0];
            if (isSameCharacter) {
                currArr[1] = prevArr[1] + 1;
            }

            stack.push(currArr);
            for (int j = 0; j < k && currArr[1] == k; j++) {
                stack.pop();
            }
        }

        StringBuilder sb = new StringBuilder();
        while (!stack.empty()) {
            int[] curr = stack.pop();
            sb.append((char) (curr[0] + 'a'));
        }
        String res = sb.reverse().toString();
        return res;
    }
}
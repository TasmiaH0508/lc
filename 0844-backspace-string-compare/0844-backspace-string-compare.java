class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> stackS = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '#' && !stackS.empty()) {
                stackS.pop();
            } else if (s.charAt(i) != '#') {
                stackS.push(s.charAt(i));
            }
        }

        Stack<Character> stackT = new Stack<>();
        for (int i = 0; i < t.length(); i++) {
            if (t.charAt(i) == '#' && !stackT.empty()) {
                stackT.pop();
            } else if (t.charAt(i) != '#') {
                stackT.push(t.charAt(i));
            }
        }

        if (stackS.size() != stackT.size()) {
            return false;
        }

        while (!stackS.empty() && !stackT.empty()) {
            int charS = stackS.pop();
            int charT = stackT.pop();

            if (charS != charT) {
                return false;
            }
        }
        return true;
    }
}
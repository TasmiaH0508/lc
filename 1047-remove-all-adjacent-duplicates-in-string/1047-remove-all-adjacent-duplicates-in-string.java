class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> lastAdded = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            boolean isDuplicatesPresent = false;
            while (!lastAdded.empty()) {
                char prev = lastAdded.peek();
                if (curr != prev) {
                    break;
                }

                lastAdded.pop();
                isDuplicatesPresent = true;
            }
            
            if (!isDuplicatesPresent) {
                lastAdded.push(curr);
            }
        }

        StringBuilder sb = new StringBuilder();
        while (!lastAdded.empty()) {
            sb.append(lastAdded.pop());
        }
        return sb.reverse().toString();
    }
}
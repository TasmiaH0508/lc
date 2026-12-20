class Solution {
    public String removeDuplicateLetters(String s) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            char currChar = s.charAt(i);
            freq[currChar - 'a']++;
        }

        Stack<Character> recentlyAdded = new Stack<>();
        Set<Character> alreadyAdded = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            if (alreadyAdded.contains(curr)) {
                freq[curr - 'a']--;
                continue;
            }

            while (!recentlyAdded.empty()) {
                char prev = recentlyAdded.peek();
                if (prev < curr) {
                    break;
                }

                boolean isDeletePrev = (curr <= prev) && (freq[prev - 'a'] > 1);
                if (isDeletePrev) {
                    recentlyAdded.pop();
                    alreadyAdded.remove(prev);
                    freq[prev - 'a']--;
                } else {
                    break;
                }
            }

            recentlyAdded.push(curr);
            alreadyAdded.add(curr);
        }

        StringBuilder sb = new StringBuilder();
        while (!recentlyAdded.empty()) {
            char curr = recentlyAdded.pop();
            sb.append(curr);
        }
        return sb.reverse().toString();
    }
}
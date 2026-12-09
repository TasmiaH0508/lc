class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>> replacements = new HashMap<>();
        for (char[] mapping : mappings) {
            char key = mapping[0];
            char r = mapping[1];
            Set<Character> currReplacements = replacements.getOrDefault(key, new HashSet<>());
            currReplacements.add(r);
            replacements.put(key, currReplacements);
        }

        int ptrS = 0;
        int ptrSub = 0;
        while (ptrS < s.length()) {
            boolean isCurrMatch = s.charAt(ptrS) == sub.charAt(ptrSub);
            Set<Character> currReplacements = replacements.get(sub.charAt(ptrSub));
            boolean hasReplacement = currReplacements != null && currReplacements.contains(s.charAt(ptrS));

            if (hasReplacement || isCurrMatch) {
                ptrS++;
                ptrSub++;
            } else {
                ptrS = ptrS - ptrSub + 1;
                ptrSub = 0;
            }

            if (ptrSub == sub.length()) {
                return true;
            }
        }
        return false;
    }
}
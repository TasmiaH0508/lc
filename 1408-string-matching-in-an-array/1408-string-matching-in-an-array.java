class Solution {
    public List<String> stringMatching(String[] words) {
        Set<String> res = new HashSet<>();
        for (int i = 0; i < words.length; i++) {
            for (int j = i + 1; j < words.length; j++) {
                String longerStr = words[i];
                String shorterStr = words[j];
                if (words[i].length() < words[j].length()) {
                    longerStr = words[j];
                    shorterStr = words[i];
                }

                if (this.isMatch(longerStr, shorterStr)) {
                    res.add(shorterStr);
                }
            }
        }

        List<String> ll = new LinkedList<>();
        for (String s : res) {
            ll.add(s);
        }
        return ll;
    }

    public boolean isMatch(String longerStr, String shorterStr) {
        char[] longerArr = longerStr.toCharArray();
        char[] shorterArr = shorterStr.toCharArray();
        for (int i = 0; i <= longerArr.length - shorterArr.length; i++) {
            boolean isMatch = true;
            for (int j = 0; j < shorterArr.length; j++) {
                if (longerArr[i + j] != shorterArr[j]) {
                    isMatch = false;
                    break;
                }
            }

            if (isMatch) {
                return true;
            }
        }
        return false;
    }
}
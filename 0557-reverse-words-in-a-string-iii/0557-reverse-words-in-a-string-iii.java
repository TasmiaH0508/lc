class Solution {
    public String reverseWords(String s) {
        String[] words = s.split(" ");
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            int low = 0;
            int high = word.length() - 1;
            char[] arr = word.toCharArray();

            while (low < high) {
                char charLow = arr[low];
                char charHigh = arr[high];

                arr[low] = charHigh;
                arr[high] = charLow;
                low++;
                high--;
            }

            StringBuilder sb = new StringBuilder();
            sb.append(arr);

            res.append(sb.toString());
            if (i != words.length - 1) {
                res.append(" ");
            }
        }
        return res.toString();
    }
}
class Solution {
    public int minimumRecolors(String blocks, int k) {
        int numWhite = 0;
        for (int i = 0; i < k; i++) {
            if (blocks.charAt(i) == 'W') {
                numWhite++;
            }
        }

        int minRecolour = numWhite;
        for (int i = k; i < blocks.length(); i++) {
            char windowStartCol = blocks.charAt(i - k);
            if (windowStartCol == 'W') {
                numWhite--;
            }

            char windowEndCol = blocks.charAt(i);
            if (windowEndCol == 'W') {
                numWhite++;
            }

            minRecolour = Math.min(minRecolour, numWhite);
        }
        return minRecolour;
    }
}
class Solution {
    public int minCost(String colors, int[] neededTime) {
        int cost = 0;
        int leftPtr = 0;
        for (int i = 1; i < colors.length(); i++) {
            char prevCol = colors.charAt(leftPtr);
            char currCol = colors.charAt(i);

            if (prevCol == currCol) {
                if (neededTime[leftPtr] > neededTime[i]) {
                    cost += neededTime[i];
                } else {
                    cost += neededTime[leftPtr];
                    leftPtr = i;
                }
            } else {
                leftPtr = i;
            }
        }
        return cost;
    }
}
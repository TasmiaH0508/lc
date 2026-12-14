class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);

        int currPower = power;
        int currScore = 0;

        int low = 0;
        int high = tokens.length - 1;
        int maxScore = currScore;
        while (low <= high) {
            if (currPower >= tokens[low]) {
                currPower -= tokens[low];
                currScore++;
                low++;
            } else if (currScore > 0) {
                currPower += tokens[high];
                currScore--;
                high--;
            } else {
                break;
            }

            maxScore = Math.max(currScore, maxScore);
        }
        return maxScore;
    }
}
class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int maxSatisfied = 0;
        for (int i = 0; i < customers.length; i++) {
            if (grumpy[i] == 0) {
                maxSatisfied += customers[i];
            }
        }

        int maxIncrease = 0;
        for (int i = 0; i < minutes; i++) {
            if (grumpy[i] == 1) {
                maxIncrease += customers[i];
            }
        }

        int currIncrease = maxIncrease;
        for (int i = minutes; i < customers.length; i++) {
            if (grumpy[i] == 1) {
                currIncrease += customers[i];
            }

            if (grumpy[i - minutes] == 1) {
                currIncrease -= customers[i - minutes];
            }

            maxIncrease = Math.max(maxIncrease, currIncrease);
        }
        return maxSatisfied + maxIncrease;
    }
}
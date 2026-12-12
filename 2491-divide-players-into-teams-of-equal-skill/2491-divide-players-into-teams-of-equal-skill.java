class Solution {
    public long dividePlayers(int[] skill) {
        Arrays.sort(skill);
        int low = 0;
        int high = skill.length - 1;

        int avgSkill = skill[low] + skill[high];

        long res = 0;
        while (low < high) {
            int currSkill = skill[low] + skill[high];
            if (currSkill != avgSkill) {
                return -1;
            }

            res += (long) skill[low] * skill[high];
            low++;
            high--;
        }
        return res;
    }
}
class Solution {
    public long dividePlayers(int[] skill) {
        Map<Integer, Queue<Integer>> skillToIndex = new HashMap<>();
        int minSkill = Integer.MAX_VALUE;
        int maxSkill = Integer.MIN_VALUE;
        for (int i = 0; i < skill.length; i++) {
            minSkill = Math.min(minSkill, skill[i]);
            maxSkill = Math.max(maxSkill, skill[i]);

            Queue<Integer> q = skillToIndex.getOrDefault(skill[i], new LinkedList<>());
            q.add(i);
            skillToIndex.put(skill[i], q);
        }

        int targetSkill = minSkill + maxSkill;
        long res = 0;
        for (int i = 0; i < skill.length; i++) {
            if (skill[i] == -1) {
                continue;
            }

            Queue<Integer> currSkillQueue = skillToIndex.get(skill[i]);
            currSkillQueue.poll();

            int needed = targetSkill - skill[i];
            Queue<Integer> q = skillToIndex.getOrDefault(needed, null);

            if (q == null || q.size() == 0) {
                return -1;
            }

            int pairIndex = q.poll();
            skill[pairIndex] = -1;

            res += (long) skill[i] * needed;
        }
        return res;
    }
}
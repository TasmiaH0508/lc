class Solution {
    public int sumCounts(List<Integer> nums) {
        Integer[] arr = nums.toArray(new Integer[0]);
        int res = 0;
        for (int i = 0; i < arr.length; i++) {
            Set<Integer> appeared = new HashSet<>();
            for (int ptr = i; ptr >= 0; ptr--) {
                appeared.add(arr[ptr]);
                int currNumDistinct = appeared.size();
                res += currNumDistinct * currNumDistinct;
            }
        }
        return res;
    }
}
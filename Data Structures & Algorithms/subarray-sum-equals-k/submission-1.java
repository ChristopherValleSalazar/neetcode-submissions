class Solution {
    public int subarraySum(int[] nums, int k) {
        
        int count = 0;
        int[] preffix = new int[nums.length];
        Map<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        for (int i = 0; i < nums.length; i++) {
            if (i >= 1) {
                preffix[i] = preffix[i - 1] + nums[i];
            } else {
                preffix[i] = nums[i];
            }

            int compliment = preffix[i] - k;
            if (map.containsKey(compliment)) {
                count += map.get(compliment);
            }
            map.put(preffix[i], map.getOrDefault(preffix[i], 0) + 1);
        }
        
        return count;
    }
}
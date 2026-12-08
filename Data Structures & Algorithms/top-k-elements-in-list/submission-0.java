class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        Map<Integer, Integer> frequentNums = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            frequentNums.put(nums[i], frequentNums.getOrDefault(nums[i], 0) + 1);
        }

        List<Integer> keys = new ArrayList<>(frequentNums.keySet());
        keys.sort((a,b) -> frequentNums.get(b) - frequentNums.get(a));

        int[] topK = new int[k];
        for(int i = 0; i < k; i++) {
            topK[i] = keys.get(i);
        }

        return topK;



    }
}

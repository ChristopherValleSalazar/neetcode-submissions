class Solution {
    public int longestConsecutive(int[] nums) {
        
        Set<Integer> set = new HashSet<>();
        for(int num : nums) {
            set.add(num);
        }

        int best = 0;

        for(int num : set) {
            if(!set.contains(num - 1)) {
                int current = 1;
                int next = num + 1;
                while(set.contains(next)) {
                    current++;
                    next++;
                }

                best = Math.max(best, current);
            } else {
                continue;
            }
        }

        return best;

        

    }
}

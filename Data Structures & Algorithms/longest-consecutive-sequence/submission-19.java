class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for(int num : nums) {
            set.add(num);
        }

        int longest = 0;

        for(int n : set) {
            int count = 1;
            int num = n;

            if(!set.contains(n - 1)) {
                while(set.contains(num + 1)) {
                    num++;
                    count++;
                }
            }

            longest = Math.max(longest, count);
        }

        return longest;




    }
}

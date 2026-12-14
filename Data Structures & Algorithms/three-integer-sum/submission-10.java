class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> triplets = new ArrayList<>();
        Arrays.sort(nums);

        for(int i = 0; i < nums.length - 1; i++) {
            int left = i + 1;
            int right = nums.length - 1;

            if(i != 0) {
                if(nums[i] == nums[i - 1]) {
                    continue;
                }
            }

            while(left < right) {
                int tripletSum = nums[i] + nums[left] + nums[right];

                if(tripletSum == 0) {
                    triplets.add(List.of(nums[i], nums[left],
                     nums[right]));
                     right--;
                     left++;

                    while(left < right && nums[left] == nums[left - 1] ) {
                        left++;
                    }
                }

                else if(tripletSum < 0) {
                    left++;
                }

                else {
                    right--;
                }
            }
        }
        return triplets;
    }
}

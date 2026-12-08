class Solution {
    /**
     * @param {number[]} nums
     * @param {number} target
     * @return {number[]}
     */
    
    twoSum(nums, target) {

    const prevSeen = new Map<number, number>();

    for(let i = 0; i < nums.length; i++) {
        let compliment = target - nums[i];


        if(prevSeen.has(compliment)) {
            return [prevSeen.get(compliment), i];
        }   

        prevSeen.set(nums[i], i);

    }

    }




}

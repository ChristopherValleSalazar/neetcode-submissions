class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<>();

        for(int i = 0; i < temperatures.length; i++) {

            while(!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {

                int poppedIndx = stack.pop();
                result[poppedIndx] = i - poppedIndx; 
            }

            stack.push(i);
        }

        return result;


    }
}

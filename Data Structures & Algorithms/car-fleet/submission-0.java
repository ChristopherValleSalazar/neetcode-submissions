class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int[][] cars = new int[position.length][2];

        //[0] = position
        //[1] = speed

        for(int i = 0; i < cars.length; i++) {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }

        Arrays.sort(cars, (a, b) -> a[0] - b[0]);

        Deque<Double> timeRemaining = new ArrayDeque<>();

        for(int i = cars.length - 1; i >= 0; i--) {
            double timeLeft = (double)(target - cars[i][0]) / cars[i][1];
            
            if(timeRemaining.isEmpty()) {
                timeRemaining.push(timeLeft);
            }
            else if(!timeRemaining.isEmpty() && timeLeft > timeRemaining.peek()) {
                timeRemaining.push(timeLeft);
            }
        }

        return timeRemaining.size();

    }
}

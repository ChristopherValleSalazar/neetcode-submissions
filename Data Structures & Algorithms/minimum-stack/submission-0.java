class MinStack {

    private static class Node {
        int val;
        int min;

        Node(int val, int min) {
            this.val = val;
            this.min = min;
        }
    }

    private Deque<Node> stack;

    public MinStack() {
        stack = new ArrayDeque<>();
    }
    
    public void push(int val) {
        int min;
        Node n;

        if(stack.isEmpty()) {
            min = val;
            n = new Node(val, min);
        } else {
            Node previous = stack.peek();
            min = Math.min(val, previous.min);

            n = new Node(val, min);
        }

        stack.push(n);
    }
    
    public void pop() {
        stack.pop();
    }
    
    public int top() {
        return stack.peek().val;
    }
    
    public int getMin() {
        return stack.peek().min;
    }
}

class MinStack {
private Deque<Integer> stack;
    private Deque<Integer> mins;

    public MinStack() {
        stack = new ArrayDeque<>();
        mins = new ArrayDeque<>();
    }

    public void push(int val) {
        stack.push(val);
        int nextMin = mins.isEmpty() ? val : Math.min(val, mins.peek());
        mins.push(nextMin);
    }

    public void pop() {
        stack.pop();
        mins.pop();
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return mins.peek();
    }
}

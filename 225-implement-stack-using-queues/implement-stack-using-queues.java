class MyStack {
    // two queues -> push in O(n) and pop in O(1).
    Queue<Integer> q1;
    Queue<Integer> q2;

    public MyStack() {
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }

    public void push(int x) {
        q1.add(x);
    }

    public int pop() {
        // for the pop
        if (q1.isEmpty()) {
            return -1;
        }
        // check the size of the queue
        while (q1.size() > 1) {
            q2.add(q1.remove());
        }

        int removed = q1.remove();

        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;

        return removed;
    }

    public int top() {
        if (q1.isEmpty()) {
            return -1;
        }

        while (q1.size() > 1) {
            q2.add(q1.remove());
        }

        int temp = q1.remove();
        q2.add(temp);

        Queue<Integer> t = q1;
        q1 = q2;
        q2 = t;

        return temp;
    }

    public boolean empty() {
       return q1.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */
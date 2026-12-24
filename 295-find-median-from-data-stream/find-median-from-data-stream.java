class MedianFinder {
    Queue<Integer> smallSideHeap;
    Queue<Integer> largeSideHeap;

    public MedianFinder() {
        smallSideHeap = new PriorityQueue<>((a, b) -> b - a); // max heap.
        largeSideHeap = new PriorityQueue<>((a, b) -> a - b); // min heap.
    }

    public void addNum(int num) {
        // smallSideHeap.add(num);
        // if (smallSideHeap.size() - largeSideHeap.size() > 1 || !largeSideHeap.isEmpty()
        //         && smallSideHeap.peek() > largeSideHeap.peek()) {
        //     largeSideHeap.add(num);
        // } else if (largeSideHeap.size() - smallSideHeap.size() > 1) {
        //     smallSideHeap.add(num);
        // }
        // if(largeSideHeap.size() - smallSideHeap.size() > 1){
        //     smallSideHeap.add(largeSideHeap.poll());
        // }
        if (smallSideHeap.isEmpty() || num <= smallSideHeap.peek()) {
            smallSideHeap.add(num);
        } else {
            largeSideHeap.add(num);
        }

        if (smallSideHeap.size() > largeSideHeap.size() + 1) {
            largeSideHeap.add(smallSideHeap.poll());
        } else if (largeSideHeap.size() > smallSideHeap.size() + 1) {
            smallSideHeap.add(largeSideHeap.poll());
        }
    }

    public double findMedian() {
        if (smallSideHeap.size() == largeSideHeap.size()) {
            return ((double) smallSideHeap.peek() + largeSideHeap.peek()) / 2;
        } else if (smallSideHeap.size() > largeSideHeap.size()) {
            return smallSideHeap.peek();
        } else {
            return largeSideHeap.peek();
        }
    }
}
/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */
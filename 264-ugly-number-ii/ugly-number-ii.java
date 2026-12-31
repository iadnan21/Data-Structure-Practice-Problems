class Solution {
    public int nthUglyNumber(int n) {
        Set<Long> hs = new HashSet<>(); // to remove the duplicates

        Queue<Long> pq = new PriorityQueue<>(); // to get the min element

        // create a array of the prime factors

        int[] factors = new int[] { 2, 3, 5 };

        hs.add(1L);
        pq.offer(1L);

        long currUglyNumber = 0;
        while (n-- > 0) {
            currUglyNumber = pq.poll();

            for (int factor : factors) {
                long nextUglyNumber = currUglyNumber * factor;

                if (hs.add(nextUglyNumber)) {
                    pq.offer(nextUglyNumber);
                }
            }
        }
        return (int) currUglyNumber;
    }
}
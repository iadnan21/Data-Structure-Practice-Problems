class Solution {

    public long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public long countSubarrays(int[] nums) {
        long totalSubarrays = 0;
        // in prev we have
        // p[0] = add
        // p[1] = gcd
        //p[2] = number of subarray with the same gcd and and value
        List<long[]> prev = new ArrayList<>(); // use to how the compress state of subarrays

        for (int num : nums) {

            // for every number create a new list (single element) subarray
            List<long[]> curr = new ArrayList<>();

            curr.add(new long[] { num, num, 1L });
            for (long[] p : prev) {
                long and = p[0] & num;
                long gcd = gcd(p[1], num);

                if ((!curr.isEmpty() && curr.get(curr.size() - 1)[0] == and && curr.get(curr.size() - 1)[1] == gcd)) {
                    curr.get(curr.size() - 1)[2] += p[2];
                } else {
                    curr.add(new long[] { and, gcd, p[2] });
                }
            }
            for (long[] p : curr) {
                if (p[0] == p[1]) {
                    totalSubarrays += p[2];
                }
            }
            prev = curr;
        }
        return totalSubarrays;
    }
}
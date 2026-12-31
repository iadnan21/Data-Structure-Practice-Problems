class Solution {
    public boolean isUgly(int n) {
        if (n <= 0)
            return false; // 0 or negetive number is not ugly numbers.

        int[] primes = { 2, 3, 5 };

        for (int p : primes) {
            while (n % p == 0) {
                n /= p;
            }
        }
        return n == 1;
    }
}
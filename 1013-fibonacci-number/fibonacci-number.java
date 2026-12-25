class Solution {
    public int fib(int n) {
        // hashmap memoization approach

        Map<Integer, Integer> memo = new HashMap<>();

        if (n <= 1)
            return n;

        if (memo.containsKey(n)) {
            return memo.get(n);
        }
        // computing recusively and store in map.

        int result = fib(n - 1) + fib(n - 2);
        memo.put(n, result);

        return result;
    }
}
class Solution { 
    int result = 0;
    public int fib(int n) {
        if (n <= 1)
            return n;

        if (n >= 2) {
            result = fib(n - 1) + fib(n - 2);
        }
        return result;
    }
}
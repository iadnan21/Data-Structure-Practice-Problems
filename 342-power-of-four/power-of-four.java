class Solution {
    public boolean isPowerOfFour(int n) {
        if (n == 1){
            return true;  // base condition
        }

        if(n <= 0 || n % 4 != 0){
            return false;
        }

        return isPowerOfFour( n / 4);
    }
}
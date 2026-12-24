class Solution {
    public long appealSum(String s) {
        long totalAppeals = 0, appealsCount = 0;
        int[] lastCharPosition = new int[26];
        Arrays.fill(lastCharPosition, -1); // initially all the position is at -1.

        for (int i = 0; i < s.length(); i++) {
            int currCharIndex = s.charAt(i) - 'a';

            appealsCount += i - lastCharPosition[currCharIndex];
            totalAppeals += appealsCount;
            //update the last seen char index with the current index of the char
            lastCharPosition[currCharIndex] = i;
        }
        return totalAppeals;
    }
}
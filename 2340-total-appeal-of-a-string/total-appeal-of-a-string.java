class Solution {
    public long appealSum(String s) {
        long ans = 0;
        long currtotal = 0;
        int[] pos = new int[26];
        Arrays.fill(pos, -1);

        for (int i = 0; i < s.length(); i++) {
            int charIndex = s.charAt(i) - 'a';

            currtotal += i - pos[charIndex];
            ans += currtotal;
            pos[charIndex] = i;
        }
        return ans;
    }
}
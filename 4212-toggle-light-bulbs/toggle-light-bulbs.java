class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] cnt = new int[101];

        for (int b : bulbs) {
            cnt[b] ^= 1;
        }

        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i <= 100; i++) {
            if (cnt[i] == 1) {
                ans.add(i);
            }
        }
        return ans;
    }
}
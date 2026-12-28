class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        // first iterate through the road and check which bulb is working
        int additionalBulbs = 0;
        int[] bulb = new int[n + 1]; // basically prefix sum

        for (int i = 0; i < n; i++) {
            if (lights[i] == 0)
                continue;

            int leftIlluminate = Math.max(0, i - lights[i]);
            int rightIlluminate = Math.min(n - 1, i + lights[i]);

            bulb[leftIlluminate]++;
            bulb[rightIlluminate + 1]--;
        }
        boolean[] seen = new boolean[n]; // to check non working bulb.
        int activeElement = 0;
        for (int i = 0; i < n; i++) {
            activeElement += bulb[i];
            seen[i] = activeElement > 0;
        }
        for (int i = 0; i < n; i++) {
            if (!seen[i]) {
                additionalBulbs++;
                i += 2;
            }
        }
        return additionalBulbs;
    }
}
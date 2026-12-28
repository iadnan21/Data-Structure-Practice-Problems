class Solution {
    public int minLights(int[] lights) {
        // first make the prefix sum array
        // second checkn the seen (element which is illuminated).
        int additionalBulbs = 0;
        int n = lights.length;
        int[] bulb = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] == 0)
                continue; // nothing to do just check the element whose bulb is not working

            // for the lights[i] > 0 i.e working bulb

            // check the illumination range.
            int left = Math.max(0, i - lights[i]);
            int right = Math.min(n - 1, i + lights[i]);

            // update the bulb array with the left and right to know the illuminated area.

            bulb[left]++;
            bulb[right + 1]--; // inclusive so add the last one also.

        }

        // now create a boolean array just to check the element illuminate or not

        boolean[] visibleElement = new boolean[n];

        int activeElement = 0;

        for (int i = 0; i < n; i++) {
            activeElement += bulb[i]; // if the element is illumated will store the value.

            visibleElement[i] = activeElement > 0; // update the index 
        }

        for (int i = 0; i < n; i++) {
            if (!visibleElement[i]) {
                additionalBulbs++;
                i += 2;
            }
        }

        return additionalBulbs;
    }
}
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Calculate existing bulb coverage
        for (int i = 0; i < n; i++) {
            if (lights[i] == 0) continue;

            int left = Math.max(0, i - lights[i]);
            int right = Math.min(n - 1, i + lights[i]);

            diff[left]++;
            diff[right + 1]--;
        }

        int ans = 0;
        int active = 0;
        int coveredUntil = -1;

        for (int i = 0; i < n; i++) {

            active += diff[i];

            if (active > 0 || i <= coveredUntil) {
                continue;
            }

            ans++;

            // Place the new bulb as far right as possible
            // while still covering the current position.
            int position = Math.min(n - 1, i + 1);

            coveredUntil = position + 1;
        }

        return ans;
    }
}
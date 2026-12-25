class Solution {
    public int flipLights(int n, int presses) {
        Set<String> set = new HashSet<>();

        // Try all 16 combinations of button parities
        for (int mask = 0; mask < 16; mask++) {

            int count = Integer.bitCount(mask);

            // Check whether exactly 'presses' presses are possible
            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            StringBuilder bulbs = new StringBuilder();

            // Generate the final status of every bulb
            for (int i = 1; i <= n; i++) {

                boolean on = true;

                // Button 1: All bulbs
                if ((mask & 1) != 0) {
                    on = !on;
                }

                // Button 2: Even-positioned bulbs
                if ((mask & 2) != 0 && i % 2 == 0) {
                    on = !on;
                }

                // Button 3: Odd-positioned bulbs
                if ((mask & 4) != 0 && i % 2 == 1) {
                    on = !on;
                }

                // Button 4: Positions 1, 4, 7, 10...
                if ((mask & 8) != 0 && i % 3 == 1) {
                    on = !on;
                }

                bulbs.append(on ? '1' : '0');
            }

            set.add(bulbs.toString());
        }

        return set.size();
    }
}
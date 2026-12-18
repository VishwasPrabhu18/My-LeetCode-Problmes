class Solution {
    class LineHull {
        long[] m;
        long[] b;
        int head = 0;
        int tail = 0;

        LineHull(int n) {
            m = new long[n + 1];
            b = new long[n + 1];
        }

        void add(long slope, long intercept) {

            while (tail - head >= 2) {

                long left =
                    (b[tail - 1] - b[tail - 2])
                    * (m[tail - 1] - slope);

                long right =
                    (intercept - b[tail - 1])
                    * (m[tail - 2] - m[tail - 1]);

                if (left >= right) {
                    tail--;
                } else {
                    break;
                }
            }

            m[tail] = slope;
            b[tail] = intercept;
            tail++;
        }

        long query(long x) {

            while (head + 1 < tail &&
                   m[head + 1] * x + b[head + 1]
                   <= m[head] * x + b[head]) {
                head++;
            }

            return m[head] * x + b[head];
        }
    }

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        java.util.Arrays.fill(prev, INF);

        prev[0] = 0;

        long answer = INF;

        for (int g = 1; g <= n; g++) {

            long[] curr = new long[n + 1];
            java.util.Arrays.fill(curr, INF);

            LineHull hull = new LineHull(n);

            int l = g - 1;

            hull.add(-prefixCost[l], prev[l]);

            for (int i = g; i <= n; i++) {

                long x = prefixNums[i] + (long) k * g;

                curr[i] = x * prefixCost[i]
                        + hull.query(x);

                if (i < n && prev[i] != INF) {
                    hull.add(-prefixCost[i], prev[i]);
                }
            }

            answer = Math.min(answer, curr[n]);

            prev = curr;
        }

        return answer;
    }
}
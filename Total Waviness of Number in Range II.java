class Solution {

    static class Pair {
        long cnt;
        long wave;

        Pair(long cnt, long wave) {
            this.cnt = cnt;
            this.wave = wave;
        }
    }

    String s;
    Pair[][][][][] memo;

    public long totalWaviness(long num1, long num2) {
        return solve(num2) - solve(num1 - 1);
    }

    private long solve(long n) {
        if (n <= 0) return 0;

        s = String.valueOf(n);
        int len = s.length();

        memo = new Pair[len + 1][11][11][2][2];

        return dfs(0, 10, 10, 0, 1).wave;
    }

    private Pair dfs(int pos, int prev2, int prev1,
                     int started, int tight) {

        if (pos == s.length()) {
            return new Pair(1, 0);
        }

        if (memo[pos][prev2][prev1][started][tight] != null) {
            return memo[pos][prev2][prev1][started][tight];
        }

        int limit = (tight == 1) ? s.charAt(pos) - '0' : 9;

        long totalCnt = 0;
        long totalWave = 0;

        for (int d = 0; d <= limit; d++) {

            int ntight = (tight == 1 && d == limit) ? 1 : 0;

            Pair next;

            if (started == 0 && d == 0) {

                next = dfs(pos + 1, 10, 10, 0, ntight);

            } else {

                int add = 0;

                if (prev2 != 10) {
                    if ((prev1 > prev2 && prev1 > d) ||
                        (prev1 < prev2 && prev1 < d)) {
                        add = 1;
                    }
                }

                next = dfs(pos + 1, prev1, d, 1, ntight);

                totalWave += next.cnt * add;
            }

            totalCnt += next.cnt;
            totalWave += next.wave;
        }

        return memo[pos][prev2][prev1][started][tight]
                = new Pair(totalCnt, totalWave);
    }
}

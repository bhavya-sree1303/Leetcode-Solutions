
class Solution {
    public int waysToReachTarget(int target, int[][] types) {

        int MOD = 1000000007;

        int n = types.length;

        int[][] dp = new int[n + 1][target + 1];

        dp[0][0] = 1;

        for (int i = 1; i <= n; i++) {

            int count = types[i - 1][0];
            int marks = types[i - 1][1];

            for (int j = 0; j <= target; j++) {

                // Don't select any question
                dp[i][j] = dp[i - 1][j];

                // Select 1, 2, 3... questions
                for (int k = 1; k <= count; k++) {

                    int remaining = j - k * marks;

                    if (remaining < 0) {
                        break;
                    }

                    dp[i][j] = (dp[i][j] +
                                dp[i - 1][remaining]) % MOD;
                }
            }
        }

        return dp[n][target];
    }
}

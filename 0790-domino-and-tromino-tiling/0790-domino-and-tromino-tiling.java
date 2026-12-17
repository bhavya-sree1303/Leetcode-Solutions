
class Solution {
    public int numTilings(int n) {

        int MOD = 1000000007;

        int[] dp = new int[n + 1];

        dp[0] = 1;

        if (n >= 1) {
            dp[1] = 1;
        }

        if (n >= 2) {
            dp[2] = 2;
        }

        for (int i = 3; i <= n; i++) {

            dp[i] = (int)((2L * dp[i - 1] + dp[i - 3]) % MOD);

        }

        return dp[n];
    }
}

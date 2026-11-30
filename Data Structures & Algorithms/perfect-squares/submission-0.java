class Solution {
    public int numSquares(int n) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, 10001);

        int i = 0;
        while(i * i < n + 1) dp[i * i++] = 1;

        if(dp[n] != 10001) return dp[n];

        for(int k = 2; k <= n; k++){
            int j = 0;
            while(j * j < k + 1){
                dp[k] = Math.min(dp[k], 1 + dp[k - (j * j)]);
                j++;
            }
        }

        return dp[n];

    }
}
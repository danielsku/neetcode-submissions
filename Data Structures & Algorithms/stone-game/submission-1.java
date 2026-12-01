class Solution {
    int[] piles;
    int[][] cache;
    public boolean stoneGame(int[] piles) {
        // this.piles = piles;
        // int n = piles.length;

        // this.cache = new int[n + 1][n + 1];
        // for(int[] c : cache) Arrays.fill(c, -1);

        // return dp(0, n - 1) > 0;

        return true;
    }

    private int dp(int i, int j) {
        if(i > j) return 0;
        if(cache[i][j] != -1) return cache[i][j];

        if((j - i + 1) % 2 == 0)
            return cache[i][j] = Math.max(dp(i + 1, j) + piles[i], dp(i, j - 1) + piles[j]);
        else 
            return cache[i][j] = Math.max(dp(i + 1, j) - piles[i], dp(i, j - 1) - piles[j]);

    }
}
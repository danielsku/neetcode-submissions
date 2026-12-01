class Solution {
    int[] piles;
    Integer[][][] cache;
    public int stoneGameII(int[] piles) {
        this.piles = piles;
        int n = piles.length;
        this.cache = new Integer[n][2][n + 1];
        return dp(0, 0, 1);
    }

    private int dp(int i, int t, int M){
        if(i >= piles.length) return 0;
        if(cache[i][t][M] != null) return cache[i][t][M];

        int max = t == 0 ? 0 : Integer.MAX_VALUE;
        int stones = 0;
        for(int j = 1; j <= 2*M; j++){
            if(i + j > piles.length) break;
            stones += piles[i + j - 1];
            int nM = Math.max(M, j);
            max = t == 0 ? 
                Math.max(max, stones + dp(i + j, 1, nM)) : 
                Math.min(max, dp(i + j, 0, nM));
        }


        return cache[i][t][M] = max;
    }
}
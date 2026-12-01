class Solution {
    int[][] cache;
    char[][] matrix;
    int ROWS, COLS;
    public int maximalSquare(char[][] matrix) {
        this.matrix = matrix;
        this.ROWS = matrix.length;
        this.COLS = matrix[0].length;
        this.cache = new int[ROWS][COLS];
        for(int[] c : cache) Arrays.fill(c, -1);
        int max = 0;
        for(int i = 0; i < ROWS; i++){
            for(int j = 0; j< COLS; j++){
                max = Math.max(max, dp(i, j));
            }
        }

        return max * max;
    }

    private int dp(int i, int j){
        if(i == ROWS || j == COLS || matrix[i][j] == '0') return 0;
        if(cache[i][j] != -1) return cache[i][j];

        return cache[i][j] = 1 + Math.min(dp(i + 1, j), 
        Math.min(dp(i, j + 1), dp(i + 1, j + 1)));

    }
}
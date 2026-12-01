class Solution {
    int[][] cache, matrix;
    int ROWS, COLS;
    public int countSquares(int[][] matrix) {
        this.matrix = matrix;
        this.ROWS = matrix.length;
        this.COLS = matrix[0].length;

        this.cache = new int[ROWS][COLS];
        for(int[] c : cache) Arrays.fill(c, -1);

        int total = 0;
        for(int i = 0; i < ROWS; i++){
            for(int j = 0; j < COLS; j++){
                total += dp(i, j);
            }
        }

        return total;
    }

    private int dp(int i, int j){
        if(i == ROWS || j == COLS || matrix[i][j] == 0) return 0;
        if(cache[i][j] != -1) return cache[i][j];
       

        return cache[i][j] = 1 + Math.min(dp(i + 1, j), 
                                    Math.min(dp(i, j + 1) , dp(i + 1, j + 1)));
    }
}

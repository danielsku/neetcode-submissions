class Solution {
    public boolean canJump(int[] nums) {
        if((nums[0] == 0 && nums.length > 1)) return false;

        int n = nums.length;

        boolean[] dp = new boolean[n];

        dp[0] = true;
        
        for(int i = 0; i < n; i++){
            for(int j = 0; j <= nums[i]; j++){
                if(i + j < n) dp[i + j] = dp[i];
                if(i + j >= n) dp[n - 1] = dp[i];
            }
        }

        for(boolean b : dp) System.out.println(b);

        return dp[n - 1];
    }
}

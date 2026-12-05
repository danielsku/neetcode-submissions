class Solution {
    public boolean validPartition(int[] nums) {
        boolean[] dp = new boolean[nums.length + 1];

        dp[0] = true;
        dp[1] = false;

        for(int i = 2; i <= nums.length; i++){
            boolean p1 = nums[i - 1] == nums[i - 2];
            boolean p2 = i >= 3 && p1 && nums[i - 1] == nums[i - 3];
            boolean p3 = i >= 3 && nums[i - 1] == nums[i - 2] + 1 && nums[i - 2] == nums[i - 3] + 1;
            boolean res = false;
            if(p1) res = res || dp[i - 2];
            if(p2 || p3) res = res || dp[i - 3];
            dp[i] = res;
        }

        return dp[nums.length];
    }
}

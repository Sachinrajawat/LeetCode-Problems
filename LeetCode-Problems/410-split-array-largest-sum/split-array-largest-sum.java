class Solution {
    public int solve(int[] nums, int k, int st, int end, int[][] dp){
        int ans=Integer.MAX_VALUE;
        if(k==1) return nums[end]-(st-1<0?0:nums[st-1]);
        if(dp[k][st]!=-1) return dp[k][st];
        for(int i=st;i<=end-k+1;i++){
            int sum=nums[i]-(st-1<0?0:nums[st-1]);
            ans=Math.min(ans,Math.max(sum, solve(nums, k-1, i+1, end, dp)));
        }
        
        return dp[k][st]=ans;
    }
    public int splitArray(int[] nums, int k) {
        for(int i=1;i<nums.length;i++){
            nums[i]+=nums[i-1];
        }
        int n=nums.length;
        int[][] dp=new int[k+1][n];
        for(int[] row:dp) Arrays.fill(row, -1);
        return solve(nums, k, 0, n-1, dp);
    }
}
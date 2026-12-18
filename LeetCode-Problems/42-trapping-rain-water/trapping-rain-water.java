class Solution {
    public int trap(int[] height) {
        // 1+1+2+1+1
        int n=height.length;
        int[][] leftMax=new int[n][2];
        leftMax[0][0]=height[0];
        // int[] rightMax=new int[n];
        leftMax[n-1][1]=height[n-1];
        int ans=0;
        for(int i=1;i<n;i++){
            leftMax[i][0]=Math.max(leftMax[i-1][0], height[i]);
            leftMax[n-i-1][1]=Math.max(leftMax[n-i][1], height[n-i-1]);
        }
        for(int i=0;i<n;i++){
            int diff=Math.min(leftMax[i][0], leftMax[i][1])-height[i];
            ans+=diff>=0?diff:0;
        }
        return ans;
    }
}
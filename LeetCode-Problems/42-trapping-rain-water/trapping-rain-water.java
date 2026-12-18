class Solution {
    public int trap(int[] height) {
        // 1+1+2+1+1
        int n=height.length;
        int[] leftMax=new int[n];
        leftMax[0]=height[0];
        int[] rightMax=new int[n];
        rightMax[n-1]=height[n-1];
        int ans=0;
        for(int i=1;i<n;i++){
            leftMax[i]=Math.max(leftMax[i-1], height[i]);
            rightMax[n-i-1]=Math.max(rightMax[n-i], height[n-i-1]);
        }
        for(int i=0;i<n;i++){
            int diff=Math.min(leftMax[i], rightMax[i])-height[i];
            ans+=diff>=0?diff:0;
        }
        return ans;
    }
}
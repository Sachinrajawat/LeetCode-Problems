class Solution {
    public int longestOnes(int[] nums, int k) {
        int max=0, zeroCount=0,i=0, j=0;
        int n=nums.length;
        while(i<n){
            if(nums[i]==1 || zeroCount<k){
                if(nums[i]==0) zeroCount++;
                max=Math.max(max, i-j+1);
                i++;
            }else{
                while(zeroCount==k){
                    if(nums[j]==0) zeroCount--;
                    j++;
                }
            }
        }
        // if(currCount==n) return n;
        // int max=currCount;
        return max;
    }
}
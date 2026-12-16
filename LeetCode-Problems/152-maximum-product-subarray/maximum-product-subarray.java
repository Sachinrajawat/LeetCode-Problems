class Solution {
    public int maxProduct(int[] nums) {
       int pre=1, suff=1;
       int maxPro=Integer.MIN_VALUE;
       for(int i=0;i<nums.length;i++){
        if(pre==0) pre=1;
        if(suff==0) suff=1;
        pre*=nums[i];
        suff*=nums[nums.length-i-1];
        maxPro=Math.max(maxPro, pre);
        maxPro=Math.max(maxPro, suff);
       }
       return maxPro;
    }
}
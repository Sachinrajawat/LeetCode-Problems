class Solution {
    
    public int splitArray(int[] nums, int k) {
        int n=nums.length;
        int sum=0, max=0, ans=0;
        for(int i=0;i<n;i++){
            max=Math.max(max, nums[i]);
            sum+=nums[i];
        }
        // System.out.println(max+" "+sum);
        while(max<=sum){
            int mid=max+(sum-max)/2;
            
            int c=0;
            int s=0;
            for(int i=0;i<n;i++){
                s+=nums[i];
                if(s>mid){
                    s=nums[i];
                    c++;
                }
            }
            if(s>0) c++;
            if(c<=k){
                ans=mid;
                sum=mid-1;
            }   
            else if(c>k){
                max=mid+1;
            
        }
    }
        return ans;
    }
}
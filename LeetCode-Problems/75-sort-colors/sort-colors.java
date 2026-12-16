class Solution {
    public void sortColors(int[] nums) {
        int n=nums.length;
        int[] count=new int[3];
        for(int i=0;i<n;i++){
            count[nums[i]]++;
        }
        for(int i=0;i<n;i++){
            if(count[0]>0){
                nums[i]=0;
                count[0]--;
            }else if(count[1]>0){
                nums[i]=1;
                count[1]--;
            }
            else if(count[2]>0){
                nums[i]=2;
                count[2]--;
            }
        }
    }
}
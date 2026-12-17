class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        // 4
        // -4 -1 -1 0 1 2
        List<List<Integer>> list=new ArrayList<>();
        int n=nums.length;
        for(int i=0;i<n-2;i++){
            if(nums[i]>0) break;
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int target=-nums[i];
            int j=i+1, k=n-1;
            while(j<k){
                if(nums[j]+nums[k]>target){
                    k--;
                }else if(nums[j]+nums[k]<target){
                    j++;
                }else{
                    List<Integer> l=Arrays.asList(nums[i], nums[j], nums[k]);
                    list.add(l);
                    while(k>j && nums[k]==nums[k-1]) k--;
                    while(j<k && nums[j]==nums[j+1]) j++;
                    j++;
                    k--;
                }
            }
        }
        return list;
    }
}
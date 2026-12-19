class Solution {
    public int longestConsecutive(int[] nums) {
        int maxLen=0;
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        for(var value:set){
            if(!set.contains(value-1)){
                int len=1;
                value++;
                while(set.contains(value++)){
                    len++;
                }
                maxLen=Math.max(maxLen, len);
            }
        }
        return maxLen;
    }
}
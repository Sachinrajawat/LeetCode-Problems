class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> list=new ArrayList<>();
        HashMap<Integer, Integer> map=new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
            // System.out.println(map.get(nums[i]));
            if(map.get(nums[i])>n/3 && !list.contains(nums[i])){
                list.add(nums[i]);
            }
            if(list.size()==2) return list;
        }
        return list;
    }
}
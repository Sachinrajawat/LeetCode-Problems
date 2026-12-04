class Solution {
    public void solve(List<List<Integer>> ans,int k,int n, int start, List<Integer> temp){
        // notTake
        if(k==0 && n==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(k==0 || n<0) return;
        for(int i=start;i<=9;i++){
            if(i>n) break;

            temp.add(i);
            solve(ans, k-1, n-i, i+1, temp);
            temp.remove(temp.size()-1);
        }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans=new ArrayList<>();
        int[] num=new int[9];
        List<Integer> temp=new ArrayList<>();
        solve(ans, k , n, 1, temp);
        return ans;
    }
}
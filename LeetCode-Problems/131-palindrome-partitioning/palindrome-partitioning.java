class Solution {
    public boolean isPalindrome(String s){
        int i=0, j=s.length()-1;
        while(i<=j){
            if(s.charAt(i)!=s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
    public void solve(List<List<String>> ans, int idx, String s, List<String> curr){
        if(idx>=s.length()) ans.add(new ArrayList<>(curr));
        for(int i=idx;i<s.length();i++){
            String str=s.substring(idx, i+1);
            if(isPalindrome(str)){
                curr.add(str);
                solve(ans, i+1, s, curr);
                curr.remove(curr.size()-1);
            }
        }
    }
    public List<List<String>> partition(String s) {
        List<List<String>> ans=new ArrayList<>();
        solve(ans, 0, s, new ArrayList<>());
        return ans;
    }
}
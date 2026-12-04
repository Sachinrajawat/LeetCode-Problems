class Solution {
    public void solve(Map<Integer, String> map,List<String> ans, StringBuilder sb, String digits, int idx){
        if(idx==digits.length()){
            ans.add(sb.toString());
            return;
        }
        int num=digits.charAt(idx)-'0';
        String str= map.get(num);
        for(int i=0;i<str.length();i++){
            sb.append(str.charAt(i));
            solve(map, ans, sb, digits, idx+1);
            sb.deleteCharAt(sb.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> ans=new ArrayList<>();
        if (digits == null || digits.length() == 0) return ans;
        Map<Integer, String> map = Map.of(
            2, "abc", 3, "def", 4, "ghi", 5, "jkl",
            6, "mno", 7, "pqrs", 8, "tuv", 9, "wxyz"
        );
        StringBuilder sb=new StringBuilder();
        solve(map, ans, sb, digits,0);
        return ans;
    }
}
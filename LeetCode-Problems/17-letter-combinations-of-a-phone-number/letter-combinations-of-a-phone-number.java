class Solution {
    public void solve(Map<Integer, String> map,List<String> ans, String digits){
        for(int i=0;i<digits.length();i++){
            int num=digits.charAt(i)-'0';
            String str=map.get(num);
            List<String> temp=new ArrayList<>();
            for(int j=0;j<str.length();j++){
                char ch=str.charAt(j);
                if(ans.size()>0){
                    for(int k=0;k<ans.size();k++){
                        temp.add(ans.get(k)+ch);
                    }
                }else{
                    temp.add(ch+"");
                }
            }
            ans.clear();
            ans.addAll(temp);
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> ans=new ArrayList<>();
        if (digits == null || digits.length() == 0) return ans;
        // Map<Integer, String> map=new HashMap<>();
        // map.put(2,"abc");
        // map.put(3,"def");
        // map.put(4,"ghi");
        // map.put(5,"jkl");
        // map.put(6,"mno");
        // map.put(7,"pqrs");
        // map.put(8,"tuv");
        // map.put(9,"wxyz");
        Map<Integer, String> map = Map.of(
            2, "abc", 3, "def", 4, "ghi", 5, "jkl",
            6, "mno", 7, "pqrs", 8, "tuv", 9, "wxyz"
        );
        
        solve(map, ans, digits);
        return ans;
    }
}
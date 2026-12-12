class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i=0,j=0,maxLen=0;
        Set<Character> set=new HashSet<>();
        while(i<s.length()){
            char ch=s.charAt(i);
            if(set.contains(ch)){
                while(set.contains(ch)){
                    set.remove(s.charAt(j));
                    j++;
                }
            }
            set.add(ch);
            
            maxLen=Math.max(maxLen, i-j+1);
            i++;
        }
        return maxLen;
    }
}
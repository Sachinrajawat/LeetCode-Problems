class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int maxLen=0;
        int l=0, r=0;
        HashMap<Character, Integer> map=new HashMap<>();
        int maxFreq=0;
        while(r<n){
            char ch=s.charAt(r);
            map.put(ch, map.getOrDefault(ch, 0)+1);
            maxFreq=Math.max(maxFreq, map.get(ch));
            if (r - l + 1 - maxFreq > k) {
                char chr = s.charAt(l);
                map.put(chr, map.get(chr) - 1);
                l++;
            }

            maxLen = Math.max(maxLen, r - l + 1);
            r++;
        }
        return maxLen;
    }
}
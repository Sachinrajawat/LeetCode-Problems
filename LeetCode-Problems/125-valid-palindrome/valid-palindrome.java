class Solution {
    public boolean isPalind(String s){
        int i=0, j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
    public boolean isPalindrome(String s) {
        int n=s.length();
        String str="";
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch>='A' && ch<='Z'){
                str+=(char)(ch+32);
            }else if(ch>='a' && ch<='z'){
                str+=ch;
            }else if(ch>='0' && ch<='9'){
                str+=ch;
            }
        }
        return isPalind(str);
    }
}
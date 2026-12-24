class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int st=1, end=0;
        for(int pile:piles){
            end=Math.max(end, pile);
            st=Math.min(st, pile);
        }
        int ans=end;
        while(st<=end){
            int mid=st+(end-st)/2;
            int c=0;
            for(int pile:piles){
                c+=pile/mid;
                if(pile%mid>0) c++;
                if(c>h) break;
            }
            if(c<=h){
                ans=mid;
                end=mid-1;
            }else{
                st=mid+1;
            }
        }
        return ans;
    }
}
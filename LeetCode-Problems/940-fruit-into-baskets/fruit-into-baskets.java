class Solution {
    public int totalFruit(int[] fruits) {
        int max=0;
        int n=fruits.length;
        int i=0, j=0;
        int[] type={-1, -1};
        int[] count=new int[2];
        while(i<n){
            if(type[0]==-1 || type[0]==fruits[i]){
                type[0]=fruits[i];
                count[0]++;
                i++;
            }
            else if(type[1]==-1 || type[1]==fruits[i]){
                type[1]=fruits[i];
                count[1]++;
                i++;
            }else{
                max=Math.max(max,count[0]+count[1]);
                while(count[0]>0 && count[1]>0){
                    if(type[0]==fruits[j]){
                        count[0]--;
                        if(count[0]==0) type[0]=-1;
                    }else{
                        count[1]--;
                        if(count[1]==0) type[1]=-1;
                    }
                    j++;
                }
            }
            max=Math.max(max, count[0]+count[1]);
        }
        return max;
    }
}
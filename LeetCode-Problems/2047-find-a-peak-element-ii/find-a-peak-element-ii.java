class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int m=mat.length, n=mat[0].length;
        int[] ans=new int[2];
        int st=0, end=n-1;
        while(st<=end){
            
            int mid=st+(end-st)/2;
            int max=0, row=0;
            for(int k=0;k<m;k++){
                if(mat[k][mid]>max){
                    max=mat[k][mid];
                    row=k;
                }
            }
            // System.out.println(max);
            if((row-1<0 || max>mat[row-1][mid]) && (mid-1<0 || max>mat[row][mid-1]) && (row+1>=m || max >mat[row+1][mid]) &&(mid+1>=n || max>mat[row][mid+1])){
                return new int[]{row, mid};
            }
            if(mid-1>=0 && max<mat[row][mid-1]){
                end=mid-1;
            }else if(mid+1<n && max<mat[row][mid+1]){
                st=mid+1;
            }
            // System.out.println(st+"v"+end);
        }
    return ans;
    }
}
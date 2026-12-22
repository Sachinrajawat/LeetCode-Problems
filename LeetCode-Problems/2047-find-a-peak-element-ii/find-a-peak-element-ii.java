class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int m=mat.length, n=mat[0].length;
        int[] ans=new int[2];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if((i-1<0 || mat[i][j]>mat[i-1][j]) && (j-1<0 || mat[i][j]>mat[i][j-1]) && (i+1>=m || mat[i][j] >mat[i+1][j]) &&(j+1>=n || mat[i][j]>mat[i][j+1])){
                    return new int[]{i, j};
                }
            }
        }

    return ans;
    }
}
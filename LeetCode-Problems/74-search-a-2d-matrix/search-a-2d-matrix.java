class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length, n=matrix[0].length;
        int i=0, j=m-1;
        while(i<=j){
            int mid=i+(j-i)/2;
            if(target<matrix[mid][0]){
                j=mid-1;
            }else if(target>matrix[mid][n-1]){
                i=mid+1;
            }
            else{
                int low=0, high=n-1;
                while(low<=high){
                    int mid1=low+(high-low)/2;
                    if(target==matrix[mid][mid1]){
                        return true;
                    }else if(target<matrix[mid][mid1]){
                        high=mid1-1;
                    }else{
                        low=mid1+1;
                    }
                } 
                break;           
            }
        }
        return false;
    }
}
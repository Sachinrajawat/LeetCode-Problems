class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n=cardPoints.length;
        int totalSum=0;
        for(int points:cardPoints) totalSum+=points;
        int windowSize=n-k;
        if(windowSize==0) return totalSum;
        int currSum=0;
        for(int i=0;i<windowSize;i++){
            currSum+=cardPoints[i];
        }
        int minSum=currSum;
        for(int i=windowSize;i<n;i++){
            currSum+=cardPoints[i]-cardPoints[i-windowSize];
            minSum=Math.min(currSum, minSum);
        }
        return totalSum-minSum;
    }
}
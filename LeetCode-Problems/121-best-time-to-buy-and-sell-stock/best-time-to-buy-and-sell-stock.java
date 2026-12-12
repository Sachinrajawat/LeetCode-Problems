class Solution {
    public int maxProfit(int[] prices) {
        int maxPro=0;
        int min=prices[0];
        for(int i=0;i<prices.length;i++){
            min=Math.min(prices[i], min);
            maxPro=Math.max(maxPro, prices[i]-min);
        }
        return maxPro;
    }
}
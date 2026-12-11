class Solution {
    public int maxProfit(int[] prices) {
        int l = 0;
        int r = 0;
        int res = 0;
        while (r < prices.length) {
            if (prices[r]-prices[l] > 0) {
                res = Math.max(res, prices[r]-prices[l]);
            } else {
                l = r;
            }
            r++;
        }
        return res;
    }
}

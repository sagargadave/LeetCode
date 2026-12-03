class Solution {
    public int maxProfit(int[] prices) {

        int stock = prices[0], profit = 0;

        for (int price : prices) {

            if (price < stock) {
                stock = price;
            }

            profit = Math.max(profit, price - stock);
        }

        return profit;
    }
}
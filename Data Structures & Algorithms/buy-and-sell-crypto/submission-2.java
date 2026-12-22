class Solution {
    public int maxProfit(int[] prices) {
         int maxprofit=0;
        int buy=0;
        for(int i=0;i<prices.length-1;i++)
        {
             buy=prices[i];
            int sell=prices[i+1];
            for(int j=i+1;j<prices.length;j++)
            {
                if(prices[j]>sell)
                {
                    sell=prices[j];
                }
            }
            if(sell-buy>maxprofit) maxprofit=sell-buy;
        }
        return maxprofit;
    }
}

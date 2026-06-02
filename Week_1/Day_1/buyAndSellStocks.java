public class buyAndSellStocks 
{
    public static int maxProfit(int[] prices) 
    {
        int bp = prices[0];
        int profit, mp = 0, sp;
        for(int i = 1; i < prices.length; i++)
        {
            sp = prices[i];
            if(bp < sp)
            {
                profit = sp - bp;
                if(profit > mp)
                mp = profit;
            }
            else
            bp = sp;
        }
        if(mp > 0)
        {
            return mp;
        }
        return 0;
    }
    public static void main(String args[])
    {
        int prices[] = {7,1,5,3,6,4};
        System.out.println(maxProfit(prices));
    }
}
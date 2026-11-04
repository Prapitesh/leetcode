class Solution {
    public int maxProfit(int[] prices) {
        int mi=Integer.MAX_VALUE;
        int mp=0;
        int p=0;
        for(int i=0;i<prices.length;i++)
        {
            mi=Math.min(mi,prices[i]);
            p=prices[i]-mi;
            mp=Math.max(mp,p);
        }
    return mp;
    }
}
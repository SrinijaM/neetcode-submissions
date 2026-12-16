class Solution {
    public int maxProfit(int[] prices) {
        int min=Integer.MAX_VALUE;
        int maxp=0;
     for(int price: prices){
        min=Math.min(price,min);
        int p=price-min;
        maxp=Math.max(maxp,p);
     }   
    return maxp;
    }
}

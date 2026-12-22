class Solution {
    public int[] finalPrices(int[] prices) {
        int n=prices.length;
        int[] sp = new int[n];
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(prices[j] <= prices[i]){
                    sp[i]=prices[i]-prices[j];
                    break;
                }else{
                    sp[i]=prices[i];
                }
            }
        }
        sp[n-1]=prices[n-1];
        return sp;
    }
}
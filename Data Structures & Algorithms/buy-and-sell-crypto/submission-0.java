class Solution {
    public int maxProfit(int[] p) {
        int n=p.length;
        int min=p[0];
        int profit=0;
        for(int i=0;i<n;i++){
            int pro=p[i]-min;
            if(p[i]<min){
                min=p[i];
            }
            profit=Math.max(profit,pro);
        }
        return profit;
    }
}

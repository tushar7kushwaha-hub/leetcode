class Solution {
    public int maxProfit(int[] prices) {
        int max = 0;
        int min = Integer.MAX_VALUE;
        for(int p : prices){
            if(p<min){
                min = p;
            }else{
                max+=p-min;
                min = p;
            }
        }
        return max;
    }
}
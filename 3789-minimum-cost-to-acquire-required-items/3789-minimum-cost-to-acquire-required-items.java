class Solution {
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        
        long req=Math.min(need1,need2);

        long cost=(long)Math.min(costBoth,cost1+cost2)*req;

        if(need1>need2){
            cost+=(long)(need1-need2)*Math.min(costBoth,cost1);
        }else{
            cost+=(long)(need2-need1)*Math.min(costBoth,cost2);
        }
        return cost;
    }
}
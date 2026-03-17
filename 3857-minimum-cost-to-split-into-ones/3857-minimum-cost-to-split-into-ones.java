class Solution {
    public int minCost(int n) {
        if(n==0) return 0;
        return ((n-1)*(n))/2;
    }
}
class Solution {
    public int lastRemaining(int n) {
        int head=1;
        boolean left=true;
        int step=1;

        while(n>1){
            if(left || n%2==1){
                head+=step;
            }
            step*=2;
            n=n/2;
            left=!left;
        }
        return head;
    }
}
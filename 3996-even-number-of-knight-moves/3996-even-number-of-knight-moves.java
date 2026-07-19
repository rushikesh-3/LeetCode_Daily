class Solution {
    public boolean canReach(int[] start, int[] target) {
        int d=Math.abs(start[0]-target[0]);
        int dd=Math.abs(start[1]-target[1]);
        return (d+dd)%2==0;
    }
}
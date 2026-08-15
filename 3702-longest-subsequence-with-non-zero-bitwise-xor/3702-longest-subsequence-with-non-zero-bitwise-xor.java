class Solution {
    public int longestSubsequence(int[] nums) {
        int n=nums.length;
        int xor=0;
        int cnt=0;
        for(int i:nums){
            xor=xor^i;
            if(i==0) cnt++;
        }
        if(cnt==n) return 0;
        if(xor==0) return n-1;
        return n;
    }
}
class Solution {
    public boolean uniformArray(int[] nums1) {
        int even=0,odd=0;
        int n=nums1.length;
        int omin=Integer.MAX_VALUE;
        int emin=Integer.MAX_VALUE;

        for(int i:nums1){
            if(i%2==0){
                even++;
            }
            else {
                odd++;
                omin=Math.min(omin,i);
            }
        }

        if(even==n || even==0)return true;
        for(int i:nums1){
            if(i%2==0 && i<omin) return false;
        }
        return true;
    }
}
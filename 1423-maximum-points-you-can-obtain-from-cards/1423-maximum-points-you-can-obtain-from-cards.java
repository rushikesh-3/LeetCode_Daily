class Solution {
    public int maxScore(int[] arr, int k) {
        int n=arr.length;
        int sum=0,max=0;
        for(int i=0;i<k;i++) sum+=arr[i];
        max=sum;
        int d=n-1;
        for(int i=k-1;i>=0;i--){
            sum=sum-arr[i]+arr[d];
            max=Math.max(max,sum);
            d--;
        }
        return max;
    }
}
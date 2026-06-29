class Solution {
    public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
        Arrays.sort(arr);
        int ans=1;
        int n=arr.length;

        for(int i=1;i<n;i++){
            if(arr[i]>=ans+1){
                ans++;
            }
        }
        return ans;
    }
}
class Solution {
    public int numRescueBoats(int[] arr, int limit) {
        int n=arr.length;

        Arrays.sort(arr);
        int i=0,j=n-1;
        int cnt=0;
        while(i<=j){ 
            if((arr[i]+arr[j])<=limit){
                i++;
            }
            cnt++;            
            j--;
        }

        return cnt;
    }
}
class Solution {
    public int numRescueBoats(int[] arr, int limit) {
        int n=arr.length;

        Arrays.sort(arr);
        int i=0,j=n-1;
        int sum=0,cnt=0;
        while(i<=j){
            if(arr[j]==limit){
                cnt++;
                j--;
                continue;
            }
            sum=arr[i]+arr[j];
            if(sum<=limit){
                cnt++;
                i++;
                j--;
            }
            else if(sum>limit){
                cnt++;
                j--;
            }
        }

        return cnt;
    }
}
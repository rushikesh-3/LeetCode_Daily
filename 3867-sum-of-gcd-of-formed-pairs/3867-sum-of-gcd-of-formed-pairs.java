class Solution {
    public long gcdSum(int[] nums) {
        int n=nums.length;

        int[] arr=new int[n];
        int max=nums[0];
        for(int i=0;i<n;i++){
            max=Math.max(max,nums[i]);
            arr[i]=gcd(max,nums[i]);
        }

        Arrays.sort(arr);

        int i=0,j=n-1;
        long ans=0;
        while(i<j){
            ans+=gcd(arr[i],arr[j]);
            i++;
            j--;
        }

        return ans;
    }

    public int gcd(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }

}
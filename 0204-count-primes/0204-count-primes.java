class Solution {
    public int countPrimes(int n) {
        if(n==0 || n==1) return 0;
        boolean[] arr=new boolean[n+1];
        Arrays.fill(arr,true);
        for(int i=2;i*i<=n;i++){
            if(arr[i]){
                for(int j=(i+i);j<=n;j+=i){
                    arr[j]=false;
                    //System.out.print(j+" ");
                }
            }
            //System.out.println();
        }
        int ans=0;
        for(int i=2;i<n;i++){
            if(arr[i]){
                ans++;
               // System.out.print(i+" ");
            } 
        }
        return ans;
    }
}
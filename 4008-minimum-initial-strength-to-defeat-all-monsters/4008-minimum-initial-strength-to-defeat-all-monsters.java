class Solution {
    public long minInitialStrength(int[] monsters, int[][] boosts) {
        int n=monsters.length;
        long[] arr=new long[n+1];

        for(int[] a:boosts){
            arr[a[0]]+=a[2];
            arr[a[1]+1]-=a[2];
        }
        

        for(int i=1;i<=n;i++){
            arr[i]+=arr[i-1];
        }
        
        long max=0,min=0;
        for(int i=0;i<n;i++){
            max+=monsters[i];
        }
        long mid=(min+max)/2;
        while(min<=max){
            mid=(min+max)/2;
            if(solve(mid,monsters,arr)){
                max=mid-1;
            }else{
                min=mid+1;
            }
        }

        return min;
    }
    public boolean solve(long x,int[] monsters,long[] arr){
        long st=x;

        for(int i=0;i<monsters.length;i++){
            if(st+arr[i]<monsters[i]){
                return false;
            }
            st=Math.max(0L,st-monsters[i]);
        }
        return true;
    }
}
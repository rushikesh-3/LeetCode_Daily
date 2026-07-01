class Solution {
    public String reverseStr(String s, int k) {
        int n=s.length();
        char[] arr=s.toCharArray();
        
        boolean dir=true;
        if(k>=n){
            solve(arr,0,n-1);
        }
        else{
        for(int i=0;i<n;i+=k){
            if (dir) {
    solve(arr, i, Math.min(i + k - 1, n - 1));
}
dir = !dir;
        }
        }

        StringBuilder sb=new StringBuilder();
        for(char ch:arr){
            sb.append(ch);
        }
        return sb.toString();
    }
    public void solve(char[] arr,int p1,int p2){
        
        while(p1<p2){
            char ch=arr[p2];
            arr[p2]=arr[p1];
            arr[p1]=ch;
            p1++;
            p2--;
        }
    }
}
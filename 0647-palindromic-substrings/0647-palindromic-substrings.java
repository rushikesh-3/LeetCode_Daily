class Solution {
    int ans=0;
    public int countSubstrings(String s) {
        
        int n=s.length();
        for(int i=0;i<n;i++){
            solver(s,i,i,n);
            solver(s,i,i+1,n);
        }

        return ans;
    }

    public void solver(String s,int p1,int p2,int n){

        if(p1>=0 && p2<n && s.charAt(p1)==s.charAt(p2)){
            ans++;
            solver(s,p1-1,p2+1,n);
        }
        return ;
    }
}
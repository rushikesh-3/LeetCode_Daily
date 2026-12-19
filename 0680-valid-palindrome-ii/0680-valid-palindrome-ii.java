class Solution {
    public boolean validPalindrome(String s) {
        int n=s.length();

        int p1=0,p2=n-1;

        while(p1<p2){
            if(s.charAt(p1)==s.charAt(p2)){
                p1++;
                p2--;
            }else{
                return reverse(p1+1,p2,s)||reverse(p1,p2-1,s);
            }
        }
        return true;
    }
    boolean reverse(int p1,int p2,String s){

        while(p1<p2){
            if(s.charAt(p1)!=s.charAt(p2)){
                return false;
            }
            p1++;
            p2--;
        }
        return true;
    }
}
class Solution {
    public boolean isPalindrome(int x) {
        if(x<0 || (x%10==0 && x!=0)) return false;
        int res=0;
        int or=x;
        while(x!=0){
            int rem=x%10;
            res=res*10+rem;
            x=x/10;
        }
        return or==res;
    }
}
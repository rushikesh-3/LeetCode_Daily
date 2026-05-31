class Solution {
    public String longestPalindrome(String s) {
        int n=s.length();
        if(n==0 || n==1) return s;
        int start=0;
        int end=0;
        for(int i=0;i<n;i++){
            int odd = ans(s,i,i);
            int even=ans(s,i,i+1);
            int len=Math.max(odd,even);

            if(len>end-start){
                start=i-(len-1)/2;
                end=i+len/2;
            }
        }
        return s.substring(start,end+1);
    }

    static int ans(String s,int left,int right){

        while( left>=0 && right<s.length() && s.charAt(left)==s.charAt(right) ){
            left--;
            right++;
        }
        return right-left-1;
    }
}
class Solution {
    public String gcdOfStrings(String str1, String str2) {
        int n=str1.length();
        int m=str2.length();

        if(!(str1+str2).equals(str2+str1)) return "";

        int num=gcd(n,m);

        return str2.substring(0,num);
    }

    public static int gcd(int n,int m){
        while(m!=0){
            int temp=m;
            m=n%m;
            n=temp;
        }
        return n;
    }
}
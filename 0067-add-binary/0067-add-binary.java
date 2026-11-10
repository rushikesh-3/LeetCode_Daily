class Solution {
    public String addBinary(String a, String b) {
        int carry=0;

        int n=a.length()-1;
        int m=b.length()-1;
        StringBuilder sb=new StringBuilder();
        while(n>=0 && m>=0){
            int sum=carry+a.charAt(n)-'0'+b.charAt(m)-'0';

            sb.append(sum%2);
            carry=sum/2;
            n--;
            m--;

        }

        while(n>=0){
            int sum=carry+a.charAt(n)-'0';

            sb.append(sum%2);
            carry=sum/2;
            n--;
        }

        while(m>=0){
            int sum=carry+b.charAt(m)-'0';

            sb.append(sum%2);
            carry=sum/2;
            m--;
        }

        if(carry==1) sb.append('1');

        return sb.reverse().toString();
    }
}
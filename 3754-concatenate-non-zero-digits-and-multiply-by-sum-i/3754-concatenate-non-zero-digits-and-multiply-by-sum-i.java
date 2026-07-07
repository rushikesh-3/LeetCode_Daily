class Solution {
    public long sumAndMultiply(int n) {
        StringBuilder sb = new StringBuilder(String.valueOf(n));
        StringBuilder num=new StringBuilder();

        for(int i=0;i<sb.length();i++){
            if(sb.charAt(i)!='0'){
                num.append(sb.charAt(i));
            }
        }

        int nums=0;

        for(int i=0;i<num.length();i++){
            nums+=num.charAt(i)-'0';
        }
        int a=1;
        if(num.length()>0) a=Integer.parseInt(num.toString());
        return (long)nums*(a);
    }
}
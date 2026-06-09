class Solution {
    public int totalWaviness(int num1, int num2) {

        if(num1<100 && num2<100) return 0;
        int count=0;
        num1=(num1<100)?100:num1;
        for(int i=num1;i<=num2;i++){
           String st=String.valueOf(i);

            for(int j=1;j<st.length()-1;j++){
                int pre=st.charAt(j-1)-'0';
                int cur=st.charAt(j)-'0';
                int next=st.charAt(j+1)-'0';
                if((pre>cur && next>cur) || (pre<cur && cur>next)){
                    count++;
                }
            }
        }
        return count;
    }
}
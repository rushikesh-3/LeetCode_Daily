class Solution {
    public int minOperations(String s) {
        int cnt=0;

        
            for(int i=0;i<s.length();i++){
                if( i%2==1 && s.charAt(i)!='1'){
                    cnt++;
                }

                if(i%2==0 && s.charAt(i)!='0'){
                    cnt++;
                }

            }
        
        int cnt1=0;
            for(int i=0;i<s.length();i++){
                if( i%2==1 && s.charAt(i)!='0'){
                    cnt1++;
                }

                if(i%2==0 && s.charAt(i)!='1'){
                    cnt1++;
                }

            }
        

        return Math.min(cnt,cnt1);
    }
}
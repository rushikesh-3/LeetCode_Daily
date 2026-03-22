class Solution {
    public int compress(char[] chars) {
        int cnt=1;
        int n=chars.length;
        if(n==1) return 1;
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n-1;i++){
            if(chars[i]!=chars[i+1]){
                sb.append(chars[i]);
                if(cnt>1){
                    sb.append(cnt);
                }
                cnt=1;
            }
            else{
                cnt++;
            }

        }
        sb.append(chars[n-1]);
        if(cnt>1){
            sb.append(cnt);
        }

        for(int i=0;i<sb.length();i++){
            chars[i]=sb.charAt(i);
        }
        return sb.length();
        
    }
}
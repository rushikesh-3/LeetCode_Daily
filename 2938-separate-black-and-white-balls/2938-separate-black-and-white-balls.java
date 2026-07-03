class Solution {
    public long minimumSteps(String s) {
        int n=s.length();
        long ans=0;
        int left=0;
        char[] ch=s.toCharArray();
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='0'){
                ans+=(i-left);
                char c=ch[i];
                ch[i]=ch[left];
                ch[left]=c;
                left++;
            }
        }
        return ans;
    }
}
class Solution {
    public long minimumSteps(String s) {
        int n=s.length();
        int left=0;
        long cnt=0;
        char arr[]=s.toCharArray();
        for(int i=0;i<n;i++){
            if(arr[i]=='0'){
                cnt+=(i-left);
                char ch=arr[i];
                arr[i]=arr[left];
                arr[left]=arr[i];
                left++;
            }
        }
        return cnt;
    }
}
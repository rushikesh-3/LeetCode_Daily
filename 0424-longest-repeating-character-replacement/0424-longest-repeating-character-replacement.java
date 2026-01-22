class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int ans=0,left=0,max=0;
        int[] arr=new int[26];

        for(int i=0;i<n;i++){
            arr[s.charAt(i)-'A']++;
            max=Math.max(max,arr[s.charAt(i)-'A']);
            if((i-left+1)-max>k){
                arr[s.charAt(left)-'A']--;
                left++;
            }
            ans=Math.max(ans,i-left+1);
        }
        return ans;
    }
}
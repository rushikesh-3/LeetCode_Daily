class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        Set<Character> ss=new HashSet<>();
        int left=0;
        int ans=0;

        for(int i=0;i<n;i++){

            if(ss.contains(s.charAt(i))){

                while(ss.contains(s.charAt(i))){
                    ss.remove(s.charAt(left));
                    left++;
                }
            }
            ans=Math.max(ans,i-left+1);
            ss.add(s.charAt(i));
        }
        return ans;
    }
}
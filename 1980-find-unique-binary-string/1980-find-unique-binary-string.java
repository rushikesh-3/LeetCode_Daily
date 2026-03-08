class Solution {
    static String ans;
    public String findDifferentBinaryString(String[] nums) {
        int n=nums.length;

        HashSet<String> set=new HashSet<>();
        for(String num:nums){
            set.add(num);
        }

        int m=nums[0].length();
        StringBuilder sb=new StringBuilder();
        ans="";
        for(int i=1;i<=m;i++){
            sb.append('0');
        }
        solve(set,sb,0);
        return ans;
    }

    public static void solve(HashSet<String> set,StringBuilder sb,int idx){
        if(idx==sb.length()){
            String val=sb.toString();
            if(!set.contains(val)){
                ans=val;
            }
            return;
        }

        sb.setCharAt(idx,'0');
        solve(set,sb,idx+1);

        if(ans.length()>0) return;
        sb.setCharAt(idx,'1');
        solve(set,sb,idx+1);
    }
}
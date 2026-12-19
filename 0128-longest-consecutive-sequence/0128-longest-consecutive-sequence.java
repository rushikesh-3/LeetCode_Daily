class Solution {
    public int longestConsecutive(int[] nums) {
        
        int n=nums.length;
        int max=0;
        Set<Integer> s=new HashSet<>();
        for(int i:nums){
            s.add(i);
        }

        for(int i:s){
            if(!s.contains(i-1)){
                int num=i;
                int cnt=0;
                while(s.contains(num)){
                    cnt++;
                    num++;
                }
                max=Math.max(max,cnt);
            }
        }
        return max;
    }
}
class Solution {
    public List<String> summaryRanges(int[] nums) {

        if(nums.length==0) return new ArrayList<>();
        List<String> ans=new ArrayList<>();

        int start=nums[0];
        int end=nums[0];
        for(int i=1;i<nums.length;i++){
            if(Math.abs(nums[i-1]-nums[i])==1){
                end=nums[i];
                continue;
            }else{
                if(start==end){
                    String x=String.valueOf(start);
                    ans.add(x);
                    start=nums[i];
                    end=nums[i];
                }else{
                    StringBuilder sb=new StringBuilder(start+"->"+end);
                    ans.add(sb.toString());
                    start=nums[i];
                    end=nums[i];
                }
            }
        }
        
        if(start==end){
                    String x=String.valueOf(start);
                    ans.add(x);

                }else{
                    StringBuilder sb=new StringBuilder(start+"->"+end);
                    ans.add(sb.toString());
                    
                }
        return ans;
    }
}
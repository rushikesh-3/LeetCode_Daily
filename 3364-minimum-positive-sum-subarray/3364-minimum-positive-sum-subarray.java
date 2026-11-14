class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        List<Integer> ls=new ArrayList<>();
        ls.add(nums.get(0));

        for(int i=1;i<nums.size();i++){
            ls.add(ls.get(i-1)+nums.get(i));
        }

        int ans=Integer.MAX_VALUE;

        
        for(int i=0;i<nums.size();i++){
            int p=i,q=i+l-1;
            while(q<nums.size() && (q-p)<r){
                int nu=ls.get(q)-(p>0?ls.get(p-1):0);
                if(nu>0) ans=Math.min(ans,nu);
                q++;
            }
        }
        return ans==Integer.MAX_VALUE?-1:ans;
    }
}
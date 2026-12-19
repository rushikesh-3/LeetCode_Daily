class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        }

        List<Map.Entry<Integer,Integer>> ls=new ArrayList<>(hm.entrySet());
        ls.sort((a,b)->b.getValue()-a.getValue());
        int[] ans=new int[k];

        for(int i=0;i<k;i++){
            ans[i]=ls.get(i).getKey();
        }
        return ans;
    }
}
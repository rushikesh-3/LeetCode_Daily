class Solution {
    public int[] limitOccurrences(int[] nums, int k) {
        ArrayList<Integer> arr=new ArrayList<>();
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
            if(mp.get(nums[i])<=k){
                arr.add(nums[i]);
            }
        }
        int[] ans = new int[arr.size()];

        for(int i = 0; i < arr.size(); i++) {
            ans[i] = arr.get(i);
        }
        return ans;
    }
}
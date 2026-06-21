class Solution {
    
    public List<List<Integer>> permute(int[] nums) {
       List<List<Integer>> list = new ArrayList<>();
        //Arrays.sort(nums);
        backtrack(list, new ArrayList<>(), nums, 0);
        return list;
    }
    private void backtrack(List<List<Integer>> list,List<Integer> l,int[] nums,int i){
        if(l.size()==nums.length)list.add(new ArrayList<>(l));
        else{
        for(int j=0;j<nums.length;j++){
            if(l.contains(nums[j]))continue;
            l.add(nums[j]);
            backtrack(list,l,nums,i+1);
            l.remove(l.size()-1);
        }}
    }
}
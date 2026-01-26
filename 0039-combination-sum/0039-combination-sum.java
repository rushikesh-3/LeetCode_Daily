class Solution {
    public List<List<Integer>> combinationSum(int[] arr, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        helper(0,arr,target,ans,new ArrayList<>());
        return ans;
    }
    public static void helper(int i,int[] arr,int target,List<List<Integer>> ans,List<Integer> curr){

        if(target==0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(i==arr.length || target<0 ) {
            return;
        }
        curr.add(arr[i]);
        helper(i,arr,target-arr[i],ans,curr);
        curr.remove(curr.size()-1);
        helper(i+1,arr,target,ans,curr);
    }
}
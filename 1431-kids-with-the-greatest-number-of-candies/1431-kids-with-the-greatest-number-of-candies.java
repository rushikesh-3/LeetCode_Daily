class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> ans=new ArrayList<>();
        int n=candies.length;

        int max=0;

        for(int i=0;i<n;i++){
            max=Math.max(max,candies[i]);
        }

        for(int i: candies){
            if((i+extraCandies)<max){
                ans.add(false);
            }
            else{
                ans.add(true);
            }
        }
        return ans;
    }
}
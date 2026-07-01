class Solution {
    public int maxDistance(List<List<Integer>> arrays) {
        
        int m=arrays.size();        
        int ans=Integer.MIN_VALUE;

        int min=arrays.get(0).get(0);
        int max=arrays.get(0).get(arrays.get(0).size()-1);


        for(int i=1;i<m;i++){
            int first=arrays.get(i).get(0);
            int last=arrays.get(i).get(arrays.get(i).size()-1);

            ans=Math.max(ans,Math.max(last-min,max-first));

            min=Math.min(min,first);
            max=Math.max(max,last);
        }
        return ans;
    }
}
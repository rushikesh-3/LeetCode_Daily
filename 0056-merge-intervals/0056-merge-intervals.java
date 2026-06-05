class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);

        List<int[]> ans=new ArrayList<>();
        
        int[] pre=intervals[0];

        for(int i=1;i<intervals.length;i++){
            int[] temp=intervals[i];
            if(pre[1]>=temp[0]){
                pre[1]=Math.max(pre[1],temp[1]);
                pre[0]=Math.min(pre[0],temp[0]);
            }
            else{
                ans.add(pre);
                pre=temp;
            }
        }
        ans.add(pre);

        return ans.toArray(new int[ans.size()][]);
    }
}
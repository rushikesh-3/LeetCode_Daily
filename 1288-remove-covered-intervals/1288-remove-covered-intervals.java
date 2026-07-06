class Solution {
    public int removeCoveredIntervals(int[][] arr) {
        Arrays.sort(arr,(a,b)->{
            if(a[0]==b[0]) return b[1]-a[1];
            return a[0]-b[0];
        });

        List<int[]> ls=new ArrayList<>();
        ls.add(arr[0]);

        for(int i=1;i<arr.length;i++){
            int[] k=ls.get(ls.size()-1);
            if(k[0]<=arr[i][0] && k[1]>=arr[i][1]){
                continue;
            }
            ls.add(arr[i]);
        }

        return ls.size();
    }
}
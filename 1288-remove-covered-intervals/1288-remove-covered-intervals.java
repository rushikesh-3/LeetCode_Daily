class Solution {
    public int removeCoveredIntervals(int[][] arr) {
        Arrays.sort(arr,(a,b)->{
            if(a[0]==b[0]) return b[1]-a[1];
            return a[0]-b[0];
        });

        int cnt=0;
        int d = arr[0][1];
        for(int i=1;i<arr.length;i++){
            if(arr[i][1]<=d){
                cnt++;
            }else{
                d=arr[i][1];
            }
        }
        return arr.length-cnt;
    }
}
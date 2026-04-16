class Solution {
    public int[] findDegrees(int[][] matrix) {
        int n=matrix.length;
        int[] res=new int[n];

        for(int i=0;i<n;i++){
            int cnt=0;
            for(int j=0;j<n;j++){
                if(matrix[j][i]==1) cnt++;
            }
            res[i]=cnt;
        }

        return res;
    }
}
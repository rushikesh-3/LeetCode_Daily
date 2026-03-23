class Solution {
    public boolean findRotation(int[][] mat, int[][] target) {
        int n=mat.length;
        boolean flag=true;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j]!=target[n-1-j][i]) {
                    flag=false;
                    break;
                }
            }
        }
        if(flag) return true;
        flag=true;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j]!=target[n-1-i][n-1-j]) {
                    flag=false;
                    break;
                }
            }
        }
        if(flag) return true;
        return false;
    }
}
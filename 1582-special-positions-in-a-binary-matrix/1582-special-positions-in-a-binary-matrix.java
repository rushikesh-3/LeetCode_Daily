class Solution {
    public int numSpecial(int[][] mat) {
        int n=mat.length;

        int[] row=new int[n];
        int[] col=new int[mat[0].length];

        Arrays.fill(row,0);
        Arrays.fill(col,0);

        for(int i=0;i<n;i++){
            for(int j=0;j<mat[i].length;j++){
                if(mat[i][j]==1){
                    row[i]++;
                    col[j]++;
                }
            }
        }
        int ans=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<mat[i].length;j++){
                if(mat[i][j]==1 && row[i]==1 && col[j]==1){
                    ans++;
                }
            }
        }
        return ans;
    }
}
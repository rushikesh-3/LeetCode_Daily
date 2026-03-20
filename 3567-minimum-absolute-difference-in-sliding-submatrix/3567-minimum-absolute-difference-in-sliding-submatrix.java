class Solution {
    public int[][] minAbsDiff(int[][] grid, int k) {
        int n=grid.length;
        int m=grid[0].length;
        int[][] ans=new int[n-k+1][m-k+1];
        
        if (k == 1) {
            return ans;
        }

        for(int i=0;i<=n-k;i++){
            for(int j=0;j<=m-k;j++){
                int[] dup=new int[k*k];
                int c=0;
                for(int a=i;a<i+k;a++){
                    for(int b=j;b<j+k;b++){
                        dup[c++]=grid[a][b];
                    }
                }

                Arrays.sort(dup);

                int anss=Integer.MAX_VALUE;

                for(int d=1;d<k*k;d++){
                    if(dup[d]!=dup[d-1]) anss=Math.min(anss,dup[d]-dup[d-1]);
                }
                ans[i][j]=(anss==Integer.MAX_VALUE?0:anss);
            }
        }

        return ans;
    }
}
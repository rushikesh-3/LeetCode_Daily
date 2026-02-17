class Solution {
    private static int dx[]={-1,1,0,0};
    private static int dy[]={0,0,-1,1};
    public int numIslands(char[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        boolean[][] visited=new boolean[m][n];
        int cnt=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1' && visited[i][j]==false){
                    dfs(m,n,i,j,grid,visited);
                    cnt++;
                }
            }
        }
        return cnt;
    }

    private static void dfs(int m,int n,int i,int j,char[][] grid,boolean[][] visited){
        if(i<0 || i>=m || j<0 || j>=n || grid[i][j]=='0' || visited[i][j]==true) return;
        visited[i][j]=true;

        for(int k=0;k<4;k++){
            int temp1=i+dx[k];
            int temp2=j+dy[k];
            dfs(m,n,temp1,temp2,grid,visited);
        }
    }
}
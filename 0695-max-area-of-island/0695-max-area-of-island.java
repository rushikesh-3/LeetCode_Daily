class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int max=0;
        int n=grid.length;
        int m=grid[0].length;
        boolean[][] visited=new boolean[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(visited[i][j] || grid[i][j]==0) continue;
                visited[i][j]=true;
                max=Math.max(max,solve(visited,grid,i,j,1));
            }
        }
        return max;
    }

    int solve(boolean visited[][],int[][] grid,int i,int j,int cnt){
        int[][] dir={{0,1},{0,-1},{1,0},{-1,0}};

        for(int[] k:dir){
            int x=i+k[0];
            int y=j+k[1];

            if(x>=0 && x<grid.length && y>=0 && y<grid[0].length && grid[x][y]==1 && !visited[x][y]){
                visited[x][y]=true;
                cnt=solve(visited,grid,x,y,cnt+1);
            }
        }
        return cnt;
    }
    
}
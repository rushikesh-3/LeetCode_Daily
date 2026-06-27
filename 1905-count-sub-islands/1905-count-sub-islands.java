class Solution {
    public int countSubIslands(int[][] grid1, int[][] grid2) {
        int n=grid1.length;
        int m=grid1[0].length;
        

        int count=0;
        boolean[][] visited=new boolean[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!visited[i][j] && grid2[i][j] == 1){
                    if(dfs(visited, grid1, grid2, i, j)){
                        count++;
                    }
                }
            }
        }
        return count;
    }
    public boolean dfs(boolean[][] visited,int[][] grid1,int[][] grid2,int i,int j){
        
        int[][] dir={{0,1},{0,-1},{1,0},{-1,0}};
        int n=grid2.length;
        int m=grid2[0].length;
        Queue<int[]> q=new ArrayDeque<>();
        visited[i][j]=true;
        q.offer(new int[]{i,j});
        boolean valid=true;
        while(!q.isEmpty()){
            int[] k=q.poll();
            if(grid1[k[0]][k[1]]==0){
                valid=false;
            }
            for(int[] l:dir){
                int x=k[0]+l[0];
                int y=k[1]+l[1];

                if(x>=0 && x<n && y>=0 && y<m && !visited[x][y] && grid2[x][y]==1){
                    visited[x][y]=true;
                    q.offer(new int[]{x,y});
                }
            }
        }
        return valid;
    }
}
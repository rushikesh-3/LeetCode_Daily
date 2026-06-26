class Solution {
    public int numEnclaves(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;

        boolean visited[][]=new boolean[n][m];

        Queue<int[]> q=new ArrayDeque<>();

        for(int i=0;i<n;i++){
            if(grid[i][0]==1){
                visited[i][0]=true;
                q.offer(new int[]{i,0});
            }
            if(grid[i][m-1]==1){
                visited[i][m-1]=true;
                q.offer(new int[]{i,m-1});
            }
        }

        for(int i=0;i<m;i++){
            if(grid[0][i]==1){
                visited[0][i]=true;
                q.offer(new int[]{0,i});
            }
            if(grid[n-1][i]==1){
                visited[n-1][i]=true;
                q.offer(new int[]{n-1,i});
            }
        }

        int[][] dir={{0,1},{0,-1},{1,0},{-1,0}};
        while(!q.isEmpty()){
            int[] k=q.poll();

            for(int[] arr:dir){
                int x=k[0]+arr[0];
                int y=k[1]+arr[1];

                if(x>=0 && x<n && y>=0 && y<m && !visited[x][y] && grid[x][y]==1){
                    visited[x][y]=true;
                    q.offer(new int[]{x,y});
                }
            }
        }

        int cnt=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1 && !visited[i][j]){
                    cnt++;
                }
            }
        }
        return cnt;
    }
}
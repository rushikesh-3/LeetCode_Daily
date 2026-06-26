class Solution {

    public int closedIsland(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        boolean[][] visited = new boolean[n][m];

        int total = 0;

        // Count all islands
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){

                if(grid[i][j] == 0 && !visited[i][j]){
                    total++;
                    bfs(grid, visited, i, j);
                }
            }
        }

        // Reset visited
        visited = new boolean[n][m];

        int boundary = 0;

        // Left and Right boundary
        for(int i = 0; i < n; i++){

            if(grid[i][0] == 0 && !visited[i][0]){
                boundary++;
                bfs(grid, visited, i, 0);
            }

            if(grid[i][m-1] == 0 && !visited[i][m-1]){
                boundary++;
                bfs(grid, visited, i, m-1);
            }
        }

        // Top and Bottom boundary
        for(int j = 0; j < m; j++){

            if(grid[0][j] == 0 && !visited[0][j]){
                boundary++;
                bfs(grid, visited, 0, j);
            }

            if(grid[n-1][j] == 0 && !visited[n-1][j]){
                boundary++;
                bfs(grid, visited, n-1, j);
            }
        }

        return total - boundary;
    }

    void bfs(int[][] grid, boolean[][] visited, int i, int j){

        int n = grid.length;
        int m = grid[0].length;

        Queue<int[]> q = new ArrayDeque<>();

        visited[i][j] = true;
        q.offer(new int[]{i, j});

        int[][] dir = {{0,1},{0,-1},{1,0},{-1,0}};

        while(!q.isEmpty()){

            int[] cur = q.poll();

            for(int[] d : dir){

                int x = cur[0] + d[0];
                int y = cur[1] + d[1];

                if(x >= 0 && x < n &&
                   y >= 0 && y < m &&
                   !visited[x][y] &&
                   grid[x][y] == 0){

                    visited[x][y] = true;
                    q.offer(new int[]{x, y});
                }
            }
        }
    }
}
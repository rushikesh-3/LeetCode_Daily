class Solution {
    public void solve(char[][] board) {
        int n=board.length;
        int m=board[0].length;
        
        Queue<int[]> q=new ArrayDeque<>();
        boolean[][] visited=new boolean[n][m];

        for(int i=0;i<m;i++){
            if(board[0][i]=='O'){
                q.offer(new int[]{0,i});
                visited[0][i]=true;
            } 
            if(board[n-1][i]=='O') {
                q.offer(new int[]{n-1,i});
                visited[n-1][i]=true;
            }
        }

        for(int i=0;i<n;i++){
            if(board[i][0]=='O'){
                q.offer(new int[]{i,0});
                visited[i][0]=true;
            } 
            if(board[i][m-1]=='O'){
                q.offer(new int[]{i,m-1});
                visited[i][m-1]=true;
            } 
        }

        int[][] dir={{-1,0},{1,0},{0,-1},{0,1}};
        while(!q.isEmpty()){
            int[] curr=q.poll();

            for(int[] di:dir){
                int x=curr[0]+di[0];
                int y=curr[1]+di[1];

                if(x<n && x>=0 && y<m && y>=0 && (!visited[x][y]) && board[x][y]=='O'){
                    visited[x][y]=true;
                    q.offer(new int[]{x,y});
                }
            }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(board[i][j]=='O' && !visited[i][j]){
                    board[i][j]='X';
                }
            }
        }

        return ;
    }
}
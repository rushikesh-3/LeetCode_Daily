class Solution {
    public void solve(char[][] board) {
        int n=board.length;
        int m=board[0].length;

        Queue<int[]> q=new ArrayDeque<>();
        boolean visited[][]=new boolean[n][m];

        for(int i=0;i<n;i++){
            if(board[i][0]=='O'){
                visited[i][0]=true;
                q.offer(new int[]{i,0});
            }
            if(board[i][m-1]=='O'){
                visited[i][m-1]=true;
                q.offer(new int[]{i,m-1});
            }
        }

        for(int i=0;i<m;i++){
            if(board[0][i]=='O'){
                visited[0][i]=true;
                q.offer(new int[]{0,i});
            }
            if(board[n-1][i]=='O'){
                visited[n-1][i]=true;
                q.offer(new int[]{n-1,i});
            }
        }

        int[][] dir={{0,1},{0,-1},{1,0},{-1,0}};

        while(!q.isEmpty()){
            int[] k=q.poll();

            for(int [] arr:dir){
                int x=k[0]+arr[0];
                int y=k[1]+arr[1];

                if(x>=0 && x<n && y>=0 && y<m && !visited[x][y] && board[x][y]=='O'){
                    visited[x][y]=true;
                    q.offer(new int[]{x,y});
                }
            }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!visited[i][j] && board[i][j]=='O'){
                    board[i][j]='X';
                }
            }
        }
        return ;
    }
}
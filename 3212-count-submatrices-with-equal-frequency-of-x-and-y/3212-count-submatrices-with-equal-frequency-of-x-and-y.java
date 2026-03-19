class Solution {
    public int numberOfSubmatrices(char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;

        int[][] x=new int[n][m];
        int[][] y=new int[n][m];

        int cnt=0;

        x[0][0]=(grid[0][0]=='X'?1:0);
        y[0][0]=(grid[0][0]=='Y'?1:0);

        for (int i = 1; i < m; i++) {
            char ch = grid[0][i];

            x[0][i] = x[0][i-1] + (ch == 'X' ? 1 : 0);  
            y[0][i] = y[0][i-1] + (ch == 'Y' ? 1 : 0);  

            if (x[0][i] > 0 && x[0][i] == y[0][i]) cnt++;
        }

       
        for (int i = 1; i < n; i++) {
            char ch = grid[i][0];

            x[i][0] = x[i-1][0] + (ch == 'X' ? 1 : 0);  
            y[i][0] = y[i-1][0] + (ch == 'Y' ? 1 : 0);  

            if (x[i][0] > 0 && x[i][0] == y[i][0]) cnt++;
        }
        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                char ch=grid[i][j];
                
                x[i][j]=x[i-1][j]+x[i][j-1]-x[i-1][j-1]+(ch=='X'?1:0);
                y[i][j]=y[i-1][j]+y[i][j-1]-y[i-1][j-1]+(ch=='Y'?1:0);

                if(x[i][j]>0 && x[i][j]==y[i][j]) cnt++;
            }
        }
        return cnt;
    }
}
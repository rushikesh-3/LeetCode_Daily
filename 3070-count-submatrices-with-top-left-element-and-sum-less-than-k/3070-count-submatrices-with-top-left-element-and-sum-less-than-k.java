class Solution {
    public int countSubmatrices(int[][] grid, int k) {
        int n=grid.length;
        int m=grid[0].length;

        int arr[][]=new int [n][m];
        if(grid[0][0]>k) return 0;
        arr[0][0]=grid[0][0];
        int cnt=1;
        for(int i=1;i<m;i++) {
            arr[0][i]=arr[0][i-1]+grid[0][i];
            if(arr[0][i]<=k) cnt++;
        }

        for(int i=1;i<n;i++) {
            arr[i][0]=arr[i-1][0]+grid[i][0];
            if(arr[i][0]<=k) cnt++;
        }

        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                arr[i][j]=arr[i-1][j]+arr[i][j-1]+grid[i][j]-arr[i-1][j-1];
                if(arr[i][j]<=k) cnt++;
            }
        }
        return cnt;
    }
}
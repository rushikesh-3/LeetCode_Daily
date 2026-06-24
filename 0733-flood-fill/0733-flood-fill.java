class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc]==color) return image;

        int col=image[sr][sc];
        image[sr][sc]=color;
        Queue<int[]> q=new ArrayDeque<>();
        q.offer(new int[]{sr,sc});

        int[][] dir={{0,-1},{0,1},{1,0},{-1,0}};

        while(!q.isEmpty()){
            int[] a=q.poll();

            for(int[] i:dir){
                int x=a[0]+i[0];
                int y=a[1]+i[1];

                if(x>=0 && x<image.length && y>=0 && y<image[0].length && image[x][y]==col){
                    image[x][y]=color;
                    q.offer(new int[]{x,y});
                }
            }
        }
        return image;
    }
}
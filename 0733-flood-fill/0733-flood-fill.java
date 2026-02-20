class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc]==color) return image;
        
        int co=image[sr][sc];
        Queue<int[]> q=new ArrayDeque<>();
        q.offer(new int[]{sr,sc});
        image[sr][sc]=color;

        int[][] d={{-1,0},{1,0},{0,-1},{0,1}}; 
        while(!q.isEmpty()){
            int[] cur=q.poll();
            
            for(int[] i:d){
                int x=cur[0]+i[0];
                int y=cur[1]+i[1];

                if(x<image.length && x>=0 && y<image[0].length && y>=0 && image[x][y]==co ){
                    image[x][y]=color;
                    q.offer(new int[]{x,y});
                }
            }
        }

        return image;
    }
}
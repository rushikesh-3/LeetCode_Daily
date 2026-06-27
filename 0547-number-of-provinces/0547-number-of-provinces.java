class Solution {
    public int findCircleNum(int[][] isConnected) {
        List<List<Integer>> ls=new ArrayList<>();

        int n=isConnected.length;

        for(int i=0;i<n;i++){
            ls.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(isConnected[i][j]==1 && i!=j){
                    ls.get(i).add(j);
                    ls.get(j).add(i);
                }
            }
        }

        boolean[] vis=new boolean[n];
        int cnt=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                cnt++;
                dfs(vis,ls,i);
            }
        }

        return cnt;
    }

    public void dfs(boolean[] vis,List<List<Integer>> ls,int i){

        Queue<Integer> q=new ArrayDeque<>();
        vis[i]=true;
        q.offer(i);

        while(!q.isEmpty()){
            int x=q.poll();
            for(int j:ls.get(x)){
                if(!vis[j]){
                    vis[j]=true;
                    q.offer(j);
                }
            }
        }
    }
}
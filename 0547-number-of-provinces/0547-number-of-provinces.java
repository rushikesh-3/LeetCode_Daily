class Solution {
    public int findCircleNum(int[][] isConnected) {
        List<List<Integer>> graph=new ArrayList<>();

        int n=isConnected.length;

        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(isConnected[i][j]==1){
                    graph.get(i).add(j);
                    graph.get(j).add(i);
                }
            }
        }

        boolean []vis=new boolean[n];
        int ans=0;

        for(int i=0;i<n;i++){
            if(!vis[i]){
                ans++;
                bfs(graph,i,vis);  
            }
        }

        return ans;

    }

    private void bfs(List<List<Integer>> graph,int node,boolean[] vis){
        
        Queue<Integer> q=new LinkedList<>();
        q.offer(node);
        vis[node]=true;

        while(!q.isEmpty()){
            int cur=q.poll();
            for(int i:graph.get(cur)){
                if(!vis[i]){
                    vis[i]=true;
                    q.offer(i);
                }
            }
        }
    }
}
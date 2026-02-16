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
                dfs(graph,i,vis);  
            }
        }

        return ans;

    }

    private void dfs(List<List<Integer>> graph,int node,boolean[] vis){
        vis[node]=true;

        for(int i:graph.get(node)){
            if(!vis[i]){
                dfs(graph,i,vis);
            }
        }
    }
}
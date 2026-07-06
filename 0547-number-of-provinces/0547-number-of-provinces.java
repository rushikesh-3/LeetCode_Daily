class Solution {
    public int findCircleNum(int[][] isConnected) {
        int ans=0;
        int n=isConnected.length;
        int m=isConnected[0].length;
        List<List<Integer>> ls=new ArrayList<>();

        for(int i=0;i<n;i++){
            ls.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(isConnected[i][j]==1 && i!=j){
                    ls.get(i).add(j);
                    ls.get(j).add(i);
                }
            }
        }

        boolean[] vis=new boolean[n];

        for(int i=0;i<n;i++){
            if(!vis[i]){
                ans++;
                dfs(vis,i,ls);
            }
        }

        return ans;
    }

    public void dfs(boolean[] vis,int node,List<List<Integer>> ls){
        Queue<Integer> q=new LinkedList<>();
        q.add(node);
        vis[node]=true;
        while(!q.isEmpty()){
            int x=q.poll();
            for(int i:ls.get(x)){
                if(!vis[i]){
                    vis[i]=true;
                    q.offer(i);
                }
            }
        }
    }
}
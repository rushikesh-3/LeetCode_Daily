class Solution {
    public long countPairs(int n, int[][] edges) {
        
        List<List<Integer>> mat=new ArrayList<>();

        for(int i=0;i<n;i++){
            mat.add(new ArrayList<>());
        }

        for(int[] i:edges){
            int u=i[0];
            int v=i[1];
            mat.get(u).add(v);
            mat.get(v).add(u);
        }

        long ans=0,rem=n;
        boolean[] visited=new boolean[n];
        for(int i=0;i<n;i++){
            if(!visited[i]){
                int size=dfs(i,mat,visited);
                ans+=(long)(size)*(rem-size);
                rem-=size;
            }
        }

        return ans;
    }

    private int dfs(int node,List<List<Integer>> mat,boolean[] visited){
        visited[node]=true;
        int cnt=1;

        for(int i:mat.get(node)){
            if(!visited[i]){
                cnt+=dfs(i,mat,visited);
            }
        }
        return cnt;
    }
}
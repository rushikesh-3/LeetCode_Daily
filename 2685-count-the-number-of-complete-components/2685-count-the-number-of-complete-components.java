class Solution {
    public int countCompleteComponents(int n, int[][] edges) {
        List<List<Integer>> ls=new ArrayList<>();
        int ans=0;
        int m=edges.length;
        for(int i=0;i<n;i++){
            ls.add(new ArrayList<>());
        }
        boolean[] vis=new boolean[n];

        for(int[] e:edges){
            ls.get(e[0]).add(e[1]);
            ls.get(e[1]).add(e[0]);
        }

        for(int i=0;i<n;i++){
            if(!vis[i]){
                List<Integer> l=new ArrayList<>();
                dfs(vis,i,ls,l);
                boolean check=true;

                for(int k:l){
                    if(ls.get(k).size()!=l.size()-1){
                        check=false;
                    }
                }
                if(check) ans++;
            }
        }

        return ans;
    }

    public void dfs(boolean[] vis,int n,List<List<Integer>> ls,List<Integer> l){
        vis[n]=true;
        l.add(n);
        for(int i:ls.get(n)){
            if(!vis[i]){
                dfs(vis,i,ls,l);
            } 
        }
    }
}
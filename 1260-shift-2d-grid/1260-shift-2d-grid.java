class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int n=grid.length;
        int m=grid[0].length;
        int size=n*m;
        int[] flat=new int[n*m];
        int idx=0;
        for(int i=0;i<n;i++){
            System.arraycopy(grid[i],0,flat,idx,m);
            idx+=m;
        }

        k=k%size;

        reverse(flat,0,size-1-k);
        reverse(flat,size-k,size-1);
        reverse(flat,0,size-1);

        List<List<Integer>> ls=new ArrayList<>();

        for(int i=0;i<n;i++){
            List<Integer> l=new ArrayList<>();
            for(int j=0;j<m;j++){
                l.add(flat[i*m+j]);
            }
            ls.add(l);
        }

        return ls;
    }
    public void reverse(int[] flat,int i,int j){
        while(i<j){
            int temp=flat[i];
            flat[i]=flat[j];
            flat[j]=temp;
            i++;
            j--;
        }
    }
}
class Solution {
    public List<List<Integer>> generate(int numRows) {
        
        List<List<Integer>> ans=new ArrayList<>();

        for(int i=1;i<=numRows;i++){
            List<Integer> ls=new ArrayList<>();
            if(i==1){
                ls.add(1);
                ans.add(ls);
                continue;
            }
            if(i==2){
                ls.add(1);
                ls.add(1);
                ans.add(ls);
                continue;
            }
            ls.add(1);
            for(int j=1;j<i-1;j++){
                ls.add(ans.get(i-2).get(j-1)+ans.get(i-2).get(j));
            }
            ls.add(1);
            ans.add(ls);
        }
        return ans;
    }
}
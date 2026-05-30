class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int n=strs.length;
        HashMap<String,List<Integer>> aa=new HashMap<>();
        for(int i=0;i<n;i++){
            char[] arr=strs[i].toCharArray();
            Arrays.sort(arr);
            List<Integer> nn;
            if(aa.containsKey(new String(arr))){
                nn=aa.get(new String(arr));
                nn.add(i);
            }
            else{
                nn=new ArrayList<>();
                nn.add(i);
            }
            aa.put(new String(arr),nn);
        }

        
        List<List<String>> ans=new ArrayList<>();
        for(List<Integer> i:aa.values()){
            List<String> an=new ArrayList<>();

            for(int ii:i){
                an.add(strs[ii]);
            } 
            ans.add(an);
        }
        return ans;
    }
}
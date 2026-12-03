class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int n=strs.length;
        
        HashMap<String,List<String>> hm=new HashMap<>();

        for(int i=0;i<n;i++){

            char[] ch=strs[i].toCharArray();
            Arrays.sort(ch);
            String key=Arrays.toString(ch);

            hm.putIfAbsent(key,new ArrayList<>());
            hm.get(key).add(strs[i]);

        }

        return new ArrayList<>(hm.values());
    }
}
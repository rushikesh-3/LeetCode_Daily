class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> hs=new HashMap<>();

        for(String s:strs){
            int[] arr=new int[26];
            StringBuilder sb=new StringBuilder();
            for(int i=0;i<s.length();i++){
                arr[s.charAt(i)-'a']++;
            }
            sb.append(Arrays.toString(arr));
            String ss=sb.toString();
            if(!hs.containsKey(ss)) hs.put(ss,new ArrayList<>());
            hs.get(ss).add(s);
        }
        return new ArrayList<>(hs.values());
    }
}
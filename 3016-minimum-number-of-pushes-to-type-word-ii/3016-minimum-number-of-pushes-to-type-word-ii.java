class Solution {
    public int minimumPushes(String word) {
        HashMap<Character, Integer> hm = new HashMap<>();

        for (char c : word.toCharArray()) {
            hm.put(c, hm.getOrDefault(c, 0) + 1);
        }

        List<Map.Entry<Character, Integer>> list = new ArrayList<>(hm.entrySet());

        list.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        int ans=0;

        for(int i=0;i<list.size();i++){
            if(i<8){
                ans+=(list.get(i).getValue());
            }else if(i<16){
                ans+=(list.get(i).getValue()*2);
            }else if(i<24){
                ans+=(list.get(i).getValue()*3);
            }else{
                ans+=(list.get(i).getValue()*4);
            }
        }

        return ans;
        
    }
}
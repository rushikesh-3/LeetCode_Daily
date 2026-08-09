class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> hm=new HashMap<>();

        for(char ch:s.toCharArray()){
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }

        List<Map.Entry<Character,Integer>> list=new ArrayList<>(hm.entrySet());

        list.sort((a,b)->b.getValue()-a.getValue());

        StringBuilder sb=new StringBuilder();

        for(Map.Entry<Character,Integer> i:list){
            char ch=i.getKey();
            int fre=i.getValue();

            for(int j=0;j<fre;j++){
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}
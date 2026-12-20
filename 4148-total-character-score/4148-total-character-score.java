class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character,Integer> hm=new HashMap<>();
        int i=0;

        for(char ch:chars.toCharArray()){
            hm.put(ch,limits[i++]);
        }
        int ans=0;

        for(char ch:word.toCharArray()){
            if(hm.containsKey(ch)){
                ans++;
                hm.put(ch,hm.get(ch)-1);
                if(hm.get(ch)==0){
                    hm.remove(ch);
                }
            }
        }
        return ans;
    }
}
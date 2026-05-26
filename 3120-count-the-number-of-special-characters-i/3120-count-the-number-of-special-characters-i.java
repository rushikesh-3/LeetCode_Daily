class Solution {
    public int numberOfSpecialChars(String word) {
        
        Map<Character,Integer> mp = new HashMap<>();
        Set<Character> q = new HashSet<>();

        for(int i = 0; i < word.length(); i++) {

            char ch = word.charAt(i);

            mp.put(ch, mp.getOrDefault(ch, 0) + 1);

            char lower = Character.toLowerCase(ch);
            char upper = Character.toUpperCase(ch);

            if(mp.getOrDefault(lower, 0) > 0 &&
               mp.getOrDefault(upper, 0) > 0) {

                q.add(lower);
            }
        }

        return q.size();
    }
}
class Solution {
    public int maxActiveSectionsAfterTrade(String s) {
        int ones = 0;
        int n = s.length();
        for(char ch : s.toCharArray()){
            if(ch == '1') ones++;
        }

        int fo = -1;
        for(int j = 0; j < n; j++){
            if(s.charAt(j) == '0'){
                fo = j;
                break;
            }
        }

        if(fo == -1) return n; 

        int oo = -1;
        for(int i = n - 1; i >= 0; i--){
            if(s.charAt(i) == '0'){
                oo = i;
                break;
            }
        }

        if(oo == fo) return ones; 

        List<Integer> ls = new ArrayList<>();

        int cnt = 1; 
        for(int i = fo + 1; i <= oo; i++){
            if(s.charAt(i) == s.charAt(i - 1)){
                cnt++;
            } else {
                ls.add(cnt);
                cnt = 1; 
            }
        }
        ls.add(cnt);
        
        int max = ones;
        
        for(int i = 0; i < ls.size() - 2; i += 2){
            int currentGain = ls.get(i) + ls.get(i + 2);
            max = Math.max(max, ones + currentGain);
        }
        
        return max;
    }
}
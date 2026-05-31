class Solution {
    public List<Integer> findAnagrams(String s, String t) {
        List<Integer> ls=new ArrayList<>();
        int n=s.length();
        int m=t.length();
        if(m>n) return ls;

        int[] win=new int[26];
        int[] tar=new int[26];

        for(int i=0;i<m;i++){
            win[s.charAt(i)-'a']++;
            tar[t.charAt(i)-'a']++;
        }

        if(Arrays.equals(tar,win)) ls.add(0);

        for(int i=m;i<n;i++){
            win[s.charAt(i)-'a']++;
            win[s.charAt(i-m)-'a']--;
            if(Arrays.equals(tar,win)) ls.add(i-m+1);
        }
        return ls;
    }
}
class Solution {
    public List<Integer> findAnagrams(String s, String t) {
        List<Integer> ls=new ArrayList<>();
        int n=s.length();
        int m=t.length();
        if(m>n) return ls;

        Set<String> set=new HashSet<>();
        int[] c=new int[26];
        StringBuilder sbb=new StringBuilder();
        for(int j=0;j<m;j++){
            c[t.charAt(j)-'a']++;
        }
        sbb.append(Arrays.toString(c));
        String sss=sbb.toString();
        set.add(sss);
        for(int i=0;i<=n-m;i++){
            int[] ch=new int[26];
            StringBuilder sb=new StringBuilder();
            for(int j=i;j<i+m;j++){
                ch[s.charAt(j)-'a']++;
            }
            sb.append(Arrays.toString(ch));
            String ss=sb.toString();
            if(set.contains(ss)){
                ls.add(i);
            }
        }
        return ls;
    }
}
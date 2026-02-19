class Solution {
    public int countBinarySubstrings(String s) {
        int n=s.length();

        int i=0;
        List<Integer> list=new ArrayList<>();
        int c1=0,c2=0;
        while(i<n){
            if(s.charAt(i)=='0'){
                c1++;
            }
            else{
                if(c1!=0) list.add(c1);
                c1=0;
            }

            if(s.charAt(i)=='1'){
                c2++;
            }
            else{
                if(c2!=0) list.add(c2);
                c2=0;
            }
            i++;
        }

        if(c1!=0){
            list.add(c1);
        }
        if(c2!=0){
            list.add(c2);
        }

        int ans=0;
        if(list.size()<1) return list.size();

        for(i=1;i<list.size();i++){
            ans=ans+(Math.min(list.get(i-1),list.get(i)));
        }

        return ans;
    }
}
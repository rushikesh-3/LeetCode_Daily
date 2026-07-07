class Solution {
    public boolean isHappy(int n) {
        Set<Long> s=new HashSet<>();

        while(n!=1){
            int t=n;
            long ans=0;
            while(t!=0){
                int num=t%10;
                ans=ans+(num*num);
                t=t/10;
            }
            if(s.contains(ans)){
                return false;
            }
            s.add(ans);
            n=(int)ans;
        }
        return true;
    }
}
class Solution {
    public int bitwiseComplement(int n) {
        StringBuilder sb=new StringBuilder();

        while(n!=0){
            int m=(n&1)^1;
            sb.append(m);
            n=n>>1;
        }
        sb.reverse();
        int ans = Integer.parseInt(sb.toString(),2);
        return ans;
    }
}
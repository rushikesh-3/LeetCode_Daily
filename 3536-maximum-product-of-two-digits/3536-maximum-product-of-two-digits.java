class Solution {
    public int maxProduct(int n) {
        int m1=Integer.MIN_VALUE;
        int m2=Integer.MIN_VALUE;

        // int n1=Integer.MAX_VALUE;
        // int n2=Integer.MAX_VALUE;

        while(n!=0){
            int num=n%10;
            if(num>=m1){
                m2=m1;
                m1=num;
            }else if(num>m2){
                m2=num;
            }

            // if(num<n1){
            //     n2=n1;
            //     n1=num;
            // }else if(num<n2){
            //     n2=num;
            // }
            n=n/10;
        }
        // return Math.max(m1*m2,n1*n2);
        return m1*m2;
    }
}
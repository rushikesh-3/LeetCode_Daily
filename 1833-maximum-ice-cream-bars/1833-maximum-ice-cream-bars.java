class Solution {
    public int maxIceCream(int[] costs, int coins) {
        int max=0;

        for(int i:costs){
            max=Math.max(max,i);
        }

        int[] arr=new int[max+1];

        for(int i:costs){
            arr[i]++;
        }

        int ans=0;

        for(int i=0;i<=max;i++){
            if(arr[i]==0) continue;

            int can=Math.min(arr[i],coins/i);
            coins-=can*i;
            ans+=can;
            if(coins<i) break;
        }


        // Arrays.sort(costs);
        // int ans=0;
        // for(int i:costs){
        //     if(coins>=i){
        //         ans++;
        //         coins-=i;
        //     }else{
        //         break;
        //     }
        // }
         return ans;
    }
}
class Solution {
    public int maxIceCream(int[] costs, int coins) {
        // int max=0;

        // for(int i:costs){
        //     max=Math.max(max,i);
        // }

        // int[] arr=new int[max+1];

        // for(int i:costs){
        //     arr[i]++;
        // }

        // int ans=0;

        // for(int i:arr){
        //     if(arr[i]<=coins){
        //         ans++;
        //         coins-=arr[]
        //     }
        // }


        Arrays.sort(costs);
        int ans=0;
        for(int i:costs){
            if(coins>=i){
                ans++;
                coins-=i;
            }else{
                break;
            }
        }
        return ans;
    }
}
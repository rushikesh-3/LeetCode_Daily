class Solution {
    public int maximumLength(int[] nums) {
        int max=0;
        HashMap<Integer,Integer> hm=new HashMap<>();

        for(int i:nums){
            hm.put(i,hm.getOrDefault(i,0)+1);
        }

        if(hm.containsKey(1)){
            int c=hm.get(1);
            max=(c%2==0)?c-1:c;
        }

        for(int i:hm.keySet()){
            if(i==1) continue;
            int cnt=0;
            long j=i;
            while(j<1000000000L && hm.containsKey((int)j)){
                // if(hm.get((int)j)>=2){
                //     cnt+=2;
                //     if(j>1000000000L){
                //         cnt--;
                //         break;
                //     }
                //     j*=j;
                // }else{
                //     cnt+=1;
                //     break;
                // }
            
                if (hm.get((int)j) >= 2) {
                    if (!hm.containsKey((int)(j * j))) {
                        cnt += 1;      // last node
                        break;
                    }

                    cnt += 2;          // intermediate node
                    j *= j;
                } else {
                    cnt += 1;
                    break;
                }
            
            }

            if(j<=1000000000L && !hm.containsKey((int)j)){
                cnt-=1;
            }

            max=Math.max(max,cnt);
        }

        return max;
    }
}
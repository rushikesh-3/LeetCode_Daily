class Solution {
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> p=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<gifts.length;i++) p.offer(gifts[i]);
        for(int i=0;i<k;i++){
            int a=p.poll();
            int b = (int) Math.floor(Math.sqrt(a));
            p.offer(b);
        }

        long ans=0;
        while(!p.isEmpty()){
            ans+=p.poll();
        }
        return ans;
    }
}
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> hm=new HashMap<>();

        for(int i:nums){
            hm.put(i,hm.getOrDefault(i,0)+1);
        }
        PriorityQueue<Integer> p=new PriorityQueue<>((a,b)->hm.get(b)-hm.get(a));
        for(Map.Entry<Integer,Integer> mp:hm.entrySet()){
            
                p.offer(mp.getKey());
            
        }

        int[] ls=new int[k];
        int i=0;
        while(k-->0){
            ls[i]=p.poll();
            i++;
        }

        return ls;
    }
}
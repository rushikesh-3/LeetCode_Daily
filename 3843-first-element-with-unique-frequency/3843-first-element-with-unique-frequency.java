class Solution {
    public int firstUniqueFreq(int[] nums) {
        Map<Integer,Integer> map=new HashMap<>();
        Map<Integer,Integer> dup=new HashMap<>();
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }

        for(Integer val:map.values()){
            dup.put(val,dup.getOrDefault(val,0)+1);
        }

        for(int num:nums){
            int fre=map.get(num);
            if(dup.get(fre)==1) return num;
        }

        return -1;
        
    }
}
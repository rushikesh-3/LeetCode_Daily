class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> hm=new HashMap<>();

        int m=operations.length,n=nums.length;

        for(int i=0;i<n;i++){
            hm.put(nums[i],i);
        }

        for(int i=0;i<m;i++){
            if(hm.containsKey(operations[i][0])){
                int index = hm.get(operations[i][0]);
                nums[hm.get(operations[i][0])]=operations[i][1];
                hm.remove(operations[i][0]);
                hm.put(operations[i][1],index);
            }
        }
        return nums;
    }
}
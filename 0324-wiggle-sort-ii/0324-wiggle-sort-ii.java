class Solution {
    public void wiggleSort(int[] nums) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());

        for(int i:nums){
            pq.offer(i);
        }
        int n=nums.length;
        for(int i=1;i<n;i+=2){
            nums[i]=pq.poll();
        }

        for(int i=0;i<n;i+=2){
            nums[i]=pq.poll();
        }

    }
}
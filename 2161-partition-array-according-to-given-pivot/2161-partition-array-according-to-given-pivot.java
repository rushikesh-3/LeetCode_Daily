class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int n=nums.length;
        int pivotindex=0;

        List<Integer> ls=new ArrayList<>();
        List<Integer> l=new ArrayList<>();
        int count=0;
        for(int i=0;i<n;i++){
            if(nums[i]<pivot) ls.add(nums[i]);
            if(nums[n-1-i]>pivot) l.add(nums[n-1-i]);
            if(pivot==nums[i]) count++;
        }
        int j=0;
        for(int i:ls){
            nums[j++]=i;
        }
        for(int i=0;i<count;i++){
            nums[j++]=pivot;
        }
        for(int i=0;i<l.size();i++){
            nums[n-i-1]=l.get(i);
        }
        return nums;
    }
}
class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        int n=nums.length;
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();

        for(int i=0;i<n-3;i++){
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            for(int j=i+1;j<n-2;j++){
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;
                int p1=j+1;
                int p2=n-1;

                while(p1<p2){
                    long sum=1L*nums[p1]+nums[p2]+nums[i]+nums[j];
                    if(sum==target){
                        ans.add(Arrays.asList(nums[p1],nums[p2],nums[i],nums[j]));
                        p1++;
                        p2--;
                        while (p1 < p2 && nums[p1] == nums[p1 - 1]) p1++;
                        while (p1 < p2 && nums[p2] == nums[p2 + 1]) p2--;
                    }else if(sum>target){
                        p2--;
                    }else{
                        p1++;
                    }
                }
            }
        }
        return ans;
    }
}
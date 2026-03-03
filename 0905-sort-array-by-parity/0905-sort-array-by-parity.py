class Solution:
    def sortArrayByParity(self, nums: List[int]) -> List[int]:
        n=len(nums)
        j=0

        for i in range(n):
            if nums[i]&1==0:
                temp=nums[i]
                nums[i]=nums[j]
                nums[j]=temp
                j+=1
        
        return nums
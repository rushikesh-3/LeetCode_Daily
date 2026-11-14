class Solution {
    public int[] sortArray(int[] nums) {
        int n=nums.length-1;
        return merge(nums,0,n);
    }
    int[] merge(int[] nums,int low,int high){
        if(low>=high) return nums;
        int mid=(low+high)/2;
        merge(nums,low,mid);
        merge(nums,mid+1,high);
        return mergeSort(nums,low,mid,high);

    } 
    int[] mergeSort(int[] nums,int low,int mid,int high){
        int temp[]=new int[high-low+1];
        int i=low;
        int j=mid+1;
        int k=0;

        while(i<=mid && j<=high){
            if(nums[i]<nums[j]){
                temp[k++]=nums[i++];
            }else{
                temp[k++]=nums[j++];
            }
        }

        while(i<=mid){
            temp[k++]=nums[i++];
        }

        while(j<=high){
            temp[k++]=nums[j++];
        }

        for(i=0;i<temp.length;i++){
            nums[low+i]=temp[i];
        }
        return nums;
    }
}
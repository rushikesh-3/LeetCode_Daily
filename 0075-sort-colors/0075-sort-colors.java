class Solution {
    public void sortColors(int[] nums) {
        int start=0,end=nums.length-1,middle=0;
        while(middle<=end){
            switch(nums[middle]){
                case 0:
                    swap(nums,start,middle);
                    start++;
                    middle++;
                    break;
                case 1:
                    middle++;
                    break;
                case 2:
                    swap(nums,middle,end);
                    end--;
                    break;
            }
        }
    }
    public static void swap(int[] arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
}
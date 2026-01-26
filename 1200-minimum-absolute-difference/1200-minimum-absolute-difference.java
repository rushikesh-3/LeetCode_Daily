class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        int min=Integer.MAX_VALUE;
        int n=arr.length;
        Arrays.sort(arr);
        List<List<Integer>> list=new ArrayList<>();
        for(int i=1;i<n;i++){
            min=Math.min(min,arr[i]-arr[i-1]);
        }

        for(int i=1;i<n;i++){
            if((arr[i]-arr[i-1])==min){
                list.add(Arrays.asList(arr[i - 1], arr[i]));
            }
        }

        return list;
    }
}
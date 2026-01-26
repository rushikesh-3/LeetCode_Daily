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
            List<Integer> ls=new ArrayList<>();
            if((arr[i]-arr[i-1])==min){
                ls.add(arr[i-1]);
                ls.add(arr[i]);
                list.add(ls);
            }
        }

        return list;
    }
}
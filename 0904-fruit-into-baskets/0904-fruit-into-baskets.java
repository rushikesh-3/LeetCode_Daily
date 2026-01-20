class Solution {
    public int totalFruit(int[] arr) {
        int n=arr.length;
        int max=0,l=0,r=0;
        HashMap<Integer,Integer> hm=new HashMap<>();
        while(r<n){
            hm.put(arr[r],hm.getOrDefault(arr[r],0)+1);
            if(hm.size()>2){
                hm.put(arr[l],hm.getOrDefault(arr[l],0)-1);
                if(hm.get(arr[l])==0) hm.remove(arr[l]);
                l++;
            }
            
            if(hm.size()<=2)max=Math.max(max,r-l+1);
            r++;
        }

        return max;
    }
}
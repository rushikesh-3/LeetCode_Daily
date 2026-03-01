class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int n=nums1.length;
        int m=nums2.length;
        Set<Integer> s=new HashSet<>();
        Set<Integer> ans=new HashSet<>();
        
        for(int i:nums1){
            s.add(i);
        }

        for(int i:nums2){
            if(s.contains(i)){
                ans.add(i);
            }
        }

        int[] res=new int[ans.size()];
        int j=0;
        for(int i:ans){
            res[j++]=i;
        }
        return res;
    }
}
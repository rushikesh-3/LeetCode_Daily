class Solution {
    public String reverseVowels(String s) {
        
        int l=0,r=s.length()-1;
        char[] arr=s.toCharArray();
        while(l<r){
            String ss="aeiouAEIOU";
            if(ss.contains(String.valueOf(s.charAt(l))) && ss.contains(String.valueOf(s.charAt(r)))){
                char ch=arr[l];
                arr[l]=arr[r];
                arr[r]=ch;
                l++;
                r--;
            }
            else if(!ss.contains(String.valueOf(s.charAt(l)))){
                l++;
            }
            else if(!ss.contains(String.valueOf(s.charAt(r)))){
                r--;
            }
        }
        return new String(arr);
    }
}
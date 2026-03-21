class Solution {
    public String reverseVowels(String s) {
        int right=s.length()-1;
        int left=0;
        String str="aeiouAEIOU";
        StringBuilder sb=new StringBuilder(s);
        while(left<right){
            char l=s.charAt(left);
            char r=s.charAt(right);
            
            if(str.contains(String.valueOf(l)) && str.contains(String.valueOf(r))){
                sb.deleteCharAt(right);
                sb.deleteCharAt(left);
                sb.insert(left,r);
                sb.insert(right,l);
                
                left++;
                right--;
            }
            if(!str.contains(String.valueOf(l))) left++;
            if(!str.contains(String.valueOf(r))) right--;
        }

        return sb.toString();
    }
}
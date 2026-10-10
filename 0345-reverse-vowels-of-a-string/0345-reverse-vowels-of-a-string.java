class Solution {
    public String reverseVowels(String s) {
        
        int left=0,right=s.length()-1;
        String st="AEIOUaeiou";
        char[] ch=s.toCharArray();
        while(left<right){
            char l=s.charAt(left);
            char r=s.charAt(right);

            if(st.contains(String.valueOf(l)) && st.contains(String.valueOf(r))){
                char temp=ch[left];
                ch[left]=ch[right];
                ch[right]=temp;
                left++;
                right--;
            }else if(!st.contains(String.valueOf(l))){
                left++;
            }else if(!st.contains(String.valueOf(r))){
                right--;
            }
        }
        return new String(ch);
    }
}
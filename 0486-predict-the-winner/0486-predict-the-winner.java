class Solution {
    public boolean predictTheWinner(int[] nums) {
        int n=nums.length;
        return solve(0,n-1,0,0,nums,true);
    }
    public boolean solve(int l,int r,int ls,int rs,int[] arr,boolean turn){
        if(l==r){
            if(turn){
                ls+=arr[l];
            }else{
                rs+=arr[r];
            }
            return ls>=rs;
        }
        if (turn) {   
            boolean left=solve(l + 1, r, ls + arr[l], rs, arr, false); 
            boolean right=solve(l, r - 1, ls + arr[r], rs, arr, false); 
            return left || right;
        } else {     
            boolean left=solve(l + 1, r, ls, rs + arr[l], arr, true);  
            boolean right=solve(l, r - 1, ls, rs + arr[r], arr, true); 
            return left&&right;
        }
        
    }
}
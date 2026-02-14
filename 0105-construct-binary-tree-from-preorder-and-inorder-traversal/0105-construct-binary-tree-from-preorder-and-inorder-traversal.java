/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    private HashMap<Integer,Integer> hm;
    private int index;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        hm=new HashMap<>();
        index=0;
        for(int i=0;i<inorder.length;i++){
            hm.put(inorder[i],i);
        }
        return helper(preorder,0,preorder.length-1);
    }
    private TreeNode helper(int[] preorder,int start,int end){
        if(start>end) return null;
        int num=preorder[index];
        index++;
        TreeNode root=new TreeNode(num);
        int idx=hm.get(num);
        root.left=helper(preorder,start,idx-1);
        root.right=helper(preorder,idx+1,end);
        return root; 
    }  
}
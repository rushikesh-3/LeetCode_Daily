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
    List<TreeNode> ls=new ArrayList<>();

    public void flatten(TreeNode root) {
        helper(root);
        TreeNode cur=new TreeNode();
        cur=root;
        for(int i=1;i<ls.size();i++){
            root.left=null;
            root.right=ls.get(i);
            root=root.right;
        }
        root=cur;
        return ;
    }
    public void helper(TreeNode root){
        if(root==null) return;
        ls.add(root);
        helper(root.left);
        helper(root.right);
    }

}
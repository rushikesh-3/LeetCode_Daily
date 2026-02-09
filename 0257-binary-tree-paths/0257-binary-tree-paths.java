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
    static List<String> list;
    public List<String> binaryTreePaths(TreeNode root) {
        list=new ArrayList<>();
        path(root,"");
        return list;
    }

    public static void path(TreeNode root,String st){
        if(root==null) return ;
        st+=root.val;
        if(root.left==null && root.right==null){
            list.add(st);
        }
        else{
            path(root.left,st+"->");
            path(root.right,st+"->");
        }

    }
}
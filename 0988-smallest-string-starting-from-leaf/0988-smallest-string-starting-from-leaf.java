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

 
// class Solution {
//     String ans=null;
//     public String smallestFromLeaf(TreeNode root) {
//         if(root==null) return null;
//         helper(root,new StringBuilder());
//         return ans;
//     }

//     private void helper(TreeNode root,StringBuilder sb){
//         if(root==null) return ;
//         int n=sb.length();
//         char c=(char)('a'+root.val);
//         sb.append(c);
//         if(root.left==null && root.right==null){
//             sb.reverse();
//             String curr=sb.toString();
//             if(ans==null || curr.compareTo(ans)<0){
//                 ans=curr;
//             }
//             sb.reverse();
//         }
//         helper(root.left,sb);
//         helper(root.right,sb);
//         sb.setLength(n);
//     }
// }
class Solution {
    String ans=null;
    public String smallestFromLeaf(TreeNode root) {
        if(root==null) return null;

        Queue<Pair<TreeNode,String>> q=new LinkedList<>();
        
        q.add(new Pair<>(root,""+(char)('a'+root.val)));

        while(!q.isEmpty()){
            Pair<TreeNode,String> curr=q.poll();
            TreeNode key=curr.getKey();
            String st=curr.getValue();
            if(key.left==null && key.right==null){
                String t=new StringBuilder(st).reverse().toString();
                if(ans==null || t.compareTo(ans)<0){
                    ans=t;
                }
            }
            if(key.left!=null) q.add(new Pair<>(key.left,st+(char)('a'+key.left.val)));
            if(key.right!=null) q.add(new Pair<>(key.right,st+(char)('a'+key.right.val)));
        }
        return ans;
    }
}
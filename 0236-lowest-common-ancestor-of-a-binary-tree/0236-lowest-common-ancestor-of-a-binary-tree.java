class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) return null;

        List<TreeNode> l1 = new ArrayList<>();
        List<TreeNode> l2 = new ArrayList<>();

        helper(root, p, l1);
        helper(root, q, l2);

        int i = 0;
        TreeNode ans = null;

        while(i < l1.size() && i < l2.size()){
            if(l1.get(i) == l2.get(i)){
                ans = l1.get(i);
            } else {
                break;
            }
            i++;
        }

        return ans;
    }

    public boolean helper(TreeNode root, TreeNode target, List<TreeNode> l){
        if(root == null) return false;

        l.add(root);

        if(root == target){
            return true;
        }

        if(helper(root.left, target, l) || helper(root.right, target, l)){
            return true;
        }

        l.remove(l.size()-1);
        return false;
    }
}

class Solution {
    public boolean isSymmetric(TreeNode root) {
        return check(root.left, root.right);
    }

    public boolean check(TreeNode left, TreeNode right) {

        // If both nodes are null, they are equal
        if (left == null && right == null) {
            return true;
        }

        // If only one node is null
        if (left == null || right == null) {
            return false;
        }

        // Check values and opposite subtrees
        if (left.val != right.val) {
            return false;
        }

        return check(left.left, right.right) &&
               check(left.right, right.left);
    }
}
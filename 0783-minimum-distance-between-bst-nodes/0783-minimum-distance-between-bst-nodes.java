class Solution {

    int prev = -1;
    int min = Integer.MAX_VALUE;

    public int minDiffInBST(TreeNode root) {
        inorder(root);
        return min;
    }

    public void inorder(TreeNode root) {

        if (root == null) {
            return;
        }

        // Visit left subtree
        inorder(root.left);

        // Compare current node with previous node
        if (prev != -1) {
            min = Math.min(min, root.val - prev);
        }

        prev = root.val;

        // Visit right subtree
        inorder(root.right);
    }
}
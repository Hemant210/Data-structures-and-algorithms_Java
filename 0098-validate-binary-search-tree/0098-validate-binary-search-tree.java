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
    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode node, long min, long max) {
        if (node == null) {
            return true;
        }

        // Current node must strictly fall within (min, max)
        if (node.val <= min || node.val >= max) {
            return false;
        }

        // Left subtree: upper bound becomes current node's value
        // Right subtree: lower bound becomes current node's value
        return validate(node.left, min, node.val) &&
                validate(node.right, node.val, max);
    }
}
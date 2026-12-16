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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        rightview(root, res, 0);
        return res;
    }

    public void rightview(TreeNode curr, List<Integer> result, int currpath) {
        if (curr == null)
            return;
        if (currpath == result.size()) {
            result.add(curr.val);
        }

        rightview(curr.right, result, currpath + 1);
        rightview(curr.left, result, currpath + 1);
    }
}
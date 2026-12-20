/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    List<Integer> ans = new ArrayList<>();
    Map<TreeNode, TreeNode> child = new HashMap<>();
    Set<TreeNode> visit = new HashSet<>();

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        findparent(root);
        depthfirst(target, k);
        return ans;
    }

    public void findparent(TreeNode node) {
        if (node == null)
            return;

        if (node.left != null) {
            child.put(node.left, node);
            findparent(node.left);
        }

        if (node.right != null) {
            child.put(node.right, node);
            findparent(node.right);
        }
    }

    private void depthfirst(TreeNode node, int k) {
        if (node == null || visit.contains(node))
            return;
        visit.add(node);
        if (k == 0) {
            ans.add(node.val);
            return;
        }

        depthfirst(node.left, k - 1);
        depthfirst(node.right, k - 1);
        depthfirst(child.get(node), k - 1);
    }
}
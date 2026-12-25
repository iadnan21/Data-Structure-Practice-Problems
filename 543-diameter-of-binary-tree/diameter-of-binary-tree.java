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
    int maxDia = 0;

    public int diameter(TreeNode a) {
        if (a == null) {
            return 0;
        }

        int lh = diameter(a.left);
        int rh = diameter(a.right);

        if (lh + rh > maxDia) {
            maxDia = lh + rh;
        }

        return 1 + Math.max(lh, rh);
    }

    public int diameterOfBinaryTree(TreeNode root) {
        diameter(root);
        return maxDia;
    }
}
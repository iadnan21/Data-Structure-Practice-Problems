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
    public int minDepth(TreeNode root) {
        Queue<TreeNode> que = new LinkedList<>();
        if (root == null) {
            return 0;
        }
        que.offer(root);
        int minLevel = 1;
        while (!que.isEmpty()) {
            int size = que.size();
            while (size-- > 0) {
                TreeNode removeNode = que.poll();
                if (removeNode.left == null && removeNode.right == null) {
                    return minLevel;
                }

                if (removeNode.left != null)
                    que.offer(removeNode.left);
                if (removeNode.right != null)
                    que.offer(removeNode.right);
            }
            minLevel++;

        }
        return minLevel;
    }
}
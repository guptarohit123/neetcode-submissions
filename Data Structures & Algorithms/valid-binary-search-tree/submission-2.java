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
        return isValidBST(root , Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private boolean isValidBST(TreeNode root, int lowerBound, int upperBound) {
        if(root == null) {
            return true;
        }
        if(root.val <= lowerBound || root.val >= upperBound) {
            return false;
        }
        return isValidBST(root.left , lowerBound, root.val) 
                && isValidBST(root.right, root.val , upperBound);
    }
}

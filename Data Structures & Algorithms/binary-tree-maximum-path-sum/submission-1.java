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

    int maxPathSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        traverse(root);
        return maxPathSum;
    }
    private int traverse(TreeNode root) {
        int leftSum = 0, rightSum = 0;
        if(root.left != null) {
            leftSum = Math.max(traverse(root.left),0);
        }             
        if(root.right != null) {
            rightSum = Math.max(traverse(root.right),0);
        }
        int currNodeSum = root.val + leftSum + rightSum;
        maxPathSum = Math.max(currNodeSum , maxPathSum);
        return root.val + Math.max(leftSum, rightSum);
    }
}

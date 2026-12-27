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
    public int maxPathSum(TreeNode root) {

        int maxPathSum = Integer.MIN_VALUE;
        Deque<TreeNode> stack = new ArrayDeque<>();
        Deque<Boolean> visitedStack = new ArrayDeque<>();

        Map<TreeNode , Integer> maxAtNode = new HashMap<>();

        stack.push(root);
        visitedStack.push(false);

        while(!stack.isEmpty()) {

            TreeNode curr = stack.pop();
            boolean visited = visitedStack.pop();
            if(!visited) {
                stack.push(curr);
                visitedStack.push(true);
                if(curr.right != null) {
                    stack.push(curr.right);
                    visitedStack.push(false);
                }
                if(curr.left != null) {
                    stack.push(curr.left);
                    visitedStack.push(false);
                }
            } else {
                int leftTreeMaxSum = Math.max(maxAtNode.getOrDefault(curr.left,0),0);
                int rightTreeMaxSum = Math.max(maxAtNode.getOrDefault(curr.right,0),0);
                int currNodeSum = curr.val + leftTreeMaxSum + rightTreeMaxSum;
                maxPathSum = Math.max(maxPathSum , currNodeSum);
                maxAtNode.put(curr, curr.val + Math.max(leftTreeMaxSum,rightTreeMaxSum));
            }
        }

        return maxPathSum;

        
    }
}

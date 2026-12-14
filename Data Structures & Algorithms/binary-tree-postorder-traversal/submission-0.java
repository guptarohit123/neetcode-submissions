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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if(root == null) {
            return res;
        }
        Deque<TreeNode> stack = new ArrayDeque<>();
        Deque<Boolean> visited = new ArrayDeque<>();
        stack.push(root);
        visited.push(true);
        if(root.right != null) {
            stack.push(root.right);
            visited.push(false);
        }
        if(root.left != null) {
            stack.push(root.left);
            visited.push(false);
        }

        while(!stack.isEmpty()) {
            TreeNode curr = stack.pop();
            boolean isVisited = visited.pop();
            if(!isVisited) {
                stack.push(curr);
                visited.push(true);
                if(curr.right != null) {
                    stack.push(curr.right);
                    visited.push(false);
                }
                if(curr.left != null) {
                    stack.push(curr.left);
                    visited.push(false);
                }
            } else {
                res.add(curr.val);
            }
        }

        return res;
        
    }
}
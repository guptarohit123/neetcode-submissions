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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer,Integer> lookup = new HashMap<>();
        for(int i = 0; i < inorder.length; i++) {
            lookup.put(inorder[i],i);
        }
        return build(0, inorder.length - 1 , lookup ,  new int[1] , preorder);
    }

    private TreeNode build(int leftBound, int rightBound,
        Map<Integer,Integer> lookup , int[] preorderIdx, int[] preorder) {
        if(leftBound > rightBound) {
            return null;
        }
        int nodeval = preorder[preorderIdx[0]++];
        int mid = lookup.get(nodeval);
        TreeNode node = new TreeNode(nodeval);
        node.left = build(leftBound , mid - 1 , lookup , preorderIdx, preorder );
        node.right = build(mid + 1, rightBound, lookup , preorderIdx, preorder );
        return node;
    }
}

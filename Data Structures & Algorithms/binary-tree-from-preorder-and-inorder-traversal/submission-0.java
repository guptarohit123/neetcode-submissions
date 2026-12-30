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
        Function<Integer,Integer> lookupFn = (val) -> lookup.get(val);
        int[] preorderIdx = new int[1];
        return build(0, inorder.length - 1 , lookupFn , preorderIdx , preorder);
    }

    private TreeNode build(int leftBound, int rightBound,
        Function<Integer,Integer> lookupFn , int[] preorderIdx, int[] preorder) {
        if(leftBound > rightBound) {
            return null;
        }
        int nodeval = preorder[preorderIdx[0]++];
        int mid = lookupFn.apply(nodeval);
        TreeNode node = new TreeNode(nodeval);
        node.left = build(leftBound , mid - 1 , lookupFn , preorderIdx, preorder );
        node.right = build(mid + 1, rightBound, lookupFn , preorderIdx, preorder );
        return node;
    }
}

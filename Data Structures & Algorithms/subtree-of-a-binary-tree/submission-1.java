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

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (subRoot == null) {
            return true;
        }
        if (root == null) {
            return false;
        }
        // if root!=subroot or subtree is mismatched then check next left and right.    
        if (sameTree(root, subRoot)) {
            return true;
        }

        //first we check if left/ right are nulls
        return isSubtree(root.left, subRoot) ||
               isSubtree(root.right, subRoot);
    }

    public boolean sameTree(TreeNode root, TreeNode subRoot) {
        //base case - if both trees end return true that trees match
        if (root == null && subRoot == null) {
            return true;
        }
        //even if one is null then trees dont match
        if (root != null && subRoot != null && root.val == subRoot.val) {
            //if root matches subtree and root is further checked
            return sameTree(root.left, subRoot.left) &&
                   sameTree(root.right, subRoot.right);
        }
        
        return false;
    }
}
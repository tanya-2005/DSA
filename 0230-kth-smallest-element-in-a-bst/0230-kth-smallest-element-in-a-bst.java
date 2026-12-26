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

    int count = 0;
    int answer = 0;

    public int kthSmallest(TreeNode root, int k) {
        
        inorder(root, k);
        return answer;
    }

    public void inorder(TreeNode root, int k){

        if(root == null || count >= k){
            return;
        }

        inorder(root.left, k);

        count++;

        if(count == k){
            answer = root.val;
        }

        System.out.println(root.val);

        inorder(root.right, k);
    }
}
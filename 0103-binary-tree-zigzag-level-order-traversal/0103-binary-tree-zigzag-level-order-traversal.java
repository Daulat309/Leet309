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
    List<List<Integer>> ls = new ArrayList<>();
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        Queue<TreeNode> q = new ArrayDeque<>();
        if(root==null) return ls;
        q.offer(root);
        boolean flag = true;
        while(!q.isEmpty()){
            int s = q.size();
            List<Integer> list = new LinkedList<>();
            while(s-->0){
                TreeNode node = q.poll();
                if(!flag) list.addFirst(node.val);
                else list.addLast(node.val);
                if(node.left!=null) q.offer(node.left);
                if(node.right!=null) q.offer(node.right);
            }

            ls.add(new LinkedList<>(list));
            flag = !flag;
        }
        return ls;
    }
}
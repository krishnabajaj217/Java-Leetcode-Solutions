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

class Solution{
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if(root==null){
            return res;
        }
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        int level=1;
        while(!q.isEmpty()){
            int size = q.size();
            List<Integer> currentLevel = new ArrayList<>();
            for(int i = 0; i < size; i++){
                TreeNode cn = q.poll();
                currentLevel.add(cn.val);
                if(cn.left != null){
                    q.offer(cn.left);
                }
                if(cn.right != null){
                    q.offer(cn.right);
                }
            }
            if(level%2==0){
                Collections.reverse(currentLevel);
            }
            res.add(currentLevel);
            level++;
        }
        return res;
    }
}

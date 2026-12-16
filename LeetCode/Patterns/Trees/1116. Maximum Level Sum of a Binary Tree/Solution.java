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
    public int maxLevelSum(TreeNode root) {
        // List<Integer> res=new ArrayList<>();
        if(root==null){
            return 0;
        }
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        int level=1;
        int maxlevel=0;
        int maxsum=Integer.MIN_VALUE;
        while(!q.isEmpty()){
            int size=q.size();
            int levelsum=0;
            for(int i=0;i<size;i++){
                TreeNode cn=q.poll();
                levelsum+=cn.val;
                if(cn.left!=null){
                    q.offer(cn.left);
                }
                if(cn.right!=null){
                    q.offer(cn.right);
                }
            }
              if(levelsum>maxsum){
                    maxsum=levelsum;
                    maxlevel=level;
                }
            level++;

        }
        return maxlevel;
    }
}
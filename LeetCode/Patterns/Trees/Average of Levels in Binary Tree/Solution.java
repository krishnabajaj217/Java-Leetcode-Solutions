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
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> result=new ArrayList<>();
        if (root == null) {
             return result;
    }
    Queue<TreeNode> queue = new LinkedList<>();
    queue.offer(root);
    double avg=-1;
    while (!queue.isEmpty()) {
        int levelSize = queue.size();
        double avgsum=0;
        List<Integer> currentLevel= new ArrayList<>(levelSize);
        for (int i = 0; i < levelSize; i++) {
            TreeNode currentNode = queue.poll();
            // add current node to current level
            avgsum+=currentNode.val;
            // currentLevel.add(currentNode.val);
            
            // insert children of currentNode to queue.
            if (currentNode.left!= null) {
                queue.offer(currentNode.left);
            }
            if (currentNode.right != null) {
                queue.offer(currentNode.right);
            }
            // average=(currentNode.left+currentNode.right)/levelSize;
        }
        // double average=(currentL.left+currentLevel.right)/levelSize;
        result.add(avgsum/levelSize);
    }
    return result;
}
    }
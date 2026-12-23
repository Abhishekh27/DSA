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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> tem = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        if(root== null){
            return tem;
        }
        q.offer(root);
        int level = 0;
        while(!q.isEmpty()){
            int size  = q.size();
            List<Integer> t = new ArrayList<>();
            for(int i = 0; i< size ; i++){
             TreeNode k = q.poll();
             t.add(k.val);
            
        
                if(k.left!= null){
                    q.offer(k.left);
                }
                if(k.right!= null){
                    q.offer(k.right);
                }
       
            }
            if(level%2!=0){
                Collections.reverse(t);
            }
            level++;
            tem.add(t);
        }
            return tem;
        }
    }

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
    int count = 0 ;
    public int pathSum(TreeNode root, int targetSum)
     
     {
      HashMap<Long,Integer> map  = new HashMap<>();
       map.put(Long.valueOf(0),1);
        long sum=0;
        DFS(root,targetSum,map,0);
        return count;
    }
    void DFS(TreeNode node ,int targetsum,HashMap<Long,Integer> map,long sum)
    {
        if(node==null)return;
        int val = node.val;
        sum+=val;
        long c = sum-targetsum;
        if(map.containsKey(c)){
            count+= map.get(c);
        }
        map.put(sum,map.getOrDefault(sum,0)+1);
        DFS(node.left,targetsum,map,sum);
        DFS(node.right,targetsum,map,sum);
        map.put(sum,map.get(sum)-1);     
    }
}
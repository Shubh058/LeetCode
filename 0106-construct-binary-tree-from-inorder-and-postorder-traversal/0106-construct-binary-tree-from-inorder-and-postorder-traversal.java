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
    int used;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int l = postorder.length;
        HashMap<Integer,Integer>map = new HashMap<>();
        for(int i=0;i<l;i++)
        {
            map.put(inorder[i],i);     
        }
        used=l-1;
        return Breakandbuild(postorder,map,0,l-1);

         
    }
    TreeNode Breakandbuild(int[]postorder,HashMap<Integer,Integer>map ,int start, int end)
    {
        if(start>end)return null;
        if(used<0)return null;
        TreeNode root = new TreeNode();
        int rootval=postorder[used--];
        root.val = rootval;
        int pivotofroot = map.get(rootval);
        root.right= Breakandbuild(postorder,map,pivotofroot+1,end);
        root.left= Breakandbuild(postorder,map,start,pivotofroot-1);
       

        return root;

    }
}
       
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
class Solution { //no. of levels check krne ke lie
    public int levels(TreeNode root){
        if(root==null) return 0;
        return 1+Math.max(levels(root.left),levels(root.right));
    }
     public void nthlevel(TreeNode root,int level,int lvl,List<Integer>arr){
       if(root==null) return; //nth level ke traverse krke print krne ke lie
       if(level>lvl) return;
       if(level==lvl) arr.add(root.val);
        nthlevel(root.left,level+1,lvl,arr);
        nthlevel(root.right,level+1,lvl,arr);
    }
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        int lvl=levels(root); 
        for(int i=0;i<=lvl-1;i++){
        List<Integer>arr=new ArrayList<>(); 
        nthlevel(root,0,i,arr); //nth tranverse hr level pe print
        ans.add(arr);
        }
        return ans;
    }
   
}
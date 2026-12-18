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
        ArrayList<Integer> list = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();

        if(root == null){
            return res;
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while(!q.isEmpty()){
            TreeNode currnode = q.remove();
            if(currnode == null){
                if(res.size() % 2 != 0){
                    for(int i=0, j=list.size()-1; i<=j; i++, j--){
                        Collections.swap(list, i, j);
                    }
                }
                res.add(list);

                list = new ArrayList<>();
                
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
            }else{
                list.add(currnode.val);
                if(currnode.left != null){
                    q.add(currnode.left);
                }

                if(currnode.right != null){
                    q.add(currnode.right);
                }
            }
        }

        return res;
    }
}

class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
		
        List<List<Integer>> lst = new ArrayList<>();
        if(root==null) return lst;
        
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
        	List<Integer> temp = new ArrayList<>();
        	int size = q.size();
        	for(int i=0;i<size;i++) {
        		TreeNode a = q.poll();
                temp.add(a.val);
        		if(a!=null && a.left!=null){
                    q.add(a.left);
                }
                if(a!=null && a.right!=null){
                    q.add(a.right);
                }
        	}
        	lst.add(temp);
        	temp = new ArrayList<>();

        }
        return lst;
    }
}
class Solution { 
    HashSet<Integer> set = new HashSet<>();
    public boolean findTarget(TreeNode root, int k) {
        return dfs(root,k,set);
    }
    private boolean dfs(TreeNode root,int k, HashSet<Integer> set){
        if(root == null){
            return false;
        }
        int comp = k-root.val;
        if(set.contains(comp)){
            return true;
        }
        set.add(root.val);

        return dfs(root.left,k,set) || dfs(root.right,k,set);
    }
}
class Solution {
    int posIndex;
    HashMap<Integer, Integer> map = new HashMap<>();
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        posIndex = postorder.length-1;
        for(int i = 0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return solve(postorder,0,inorder.length-1);
    }
    public TreeNode solve(int[] postorder, int start, int end){
        if(start>end){
            return null;
        }
        int rootVal = postorder[posIndex--];
        TreeNode root = new TreeNode(rootVal);

        int index = map.get(rootVal);
        root.right = solve(postorder,index+1,end);
        root.left = solve(postorder,start,index-1);

        return root;
    }
}
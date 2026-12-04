class Solution {
    HashMap<Integer,Integer> map = new HashMap<>();
    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        for(int i = 0;i<postorder.length;i++){
            map.put(postorder[i],i);
        }
        return solve(preorder,0,preorder.length-1,postorder,0,postorder.length-1);
    }
    public TreeNode solve(int[] preorder,int prestart,int preend,int[] postorder,int poststart,int postend){
        if(prestart>preend){
            return null;
        }
        TreeNode rootVal = new TreeNode(preorder[prestart]);
        if(prestart == preend){
            return rootVal;
        }
        int leftroot = preorder[prestart+1];
        int idx = map.get(leftroot);
        int size = idx-poststart+1;

        rootVal.left = solve(preorder,prestart+1,prestart+size,postorder,poststart,idx);
        rootVal.right = solve(preorder,prestart+size+1,preend,postorder,idx+1,postend-1);
        return rootVal;
    }
}
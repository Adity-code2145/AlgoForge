class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {
        int n = nums.length;
        return solve(nums,0,n-1);
    }
    private TreeNode solve(int[] nums, int low, int high){
        if(low>high) return null;
        int mid = (low+high)/2;
        TreeNode root = new TreeNode(nums[mid]);
        root.left = solve(nums,low,mid-1);
        root.right = solve(nums,mid+1,high);
        return root;
    }
}
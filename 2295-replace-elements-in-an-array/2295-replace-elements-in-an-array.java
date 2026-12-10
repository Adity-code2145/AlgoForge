class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0;i<n;i++){
            map.put(nums[i],i);
        }
        for(int i = 0;i<m;i++){
            int idx = map.get(operations[i][0]);
            map.remove(operations[i][0]);
            map.put(operations[i][1],idx);
            nums[idx] = operations[i][1];
        }
        return nums;
    }
}
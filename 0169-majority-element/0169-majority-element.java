class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int f = 0;
        int ans = 0;
        for(int i  = 0;i<n;i++){
            if(f == 0){
                ans = nums[i];
            }
            if(ans == nums[i]){
                f++;
            }
            else{
                f--;
            }
        }
        return ans;
    }
}
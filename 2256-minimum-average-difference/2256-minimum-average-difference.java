class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalsum = 0;

        for(int num : nums){
            totalsum+=num;
        }
        long leftsum = 0;
        long mindiff = Long.MAX_VALUE;
        int ans = 0;
        for(int i =0;i<n;i++){
            leftsum += nums[i];

            long leftavg = leftsum/(i+1);

            long rightsum = totalsum-leftsum;

            long rightavg = (i == n-1)? 0 : rightsum/(n-i-1);

            long diff = Math.abs(leftavg - rightavg);

            if(diff<mindiff){
                mindiff = diff;
                ans = i;
            }
        }
        return ans;
    }
}
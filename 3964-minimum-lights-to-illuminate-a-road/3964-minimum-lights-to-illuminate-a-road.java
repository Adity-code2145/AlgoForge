class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n+1];
        for(int i =0;i<n;i++){
            int v = lights[i];
            if(v>0){
                int left = Math.max(0,i-v);
                int right = Math.min(n-1,i+v);
                diff[left]++;
                if(right+1 < diff.length){
                    diff[right +1]--;
                }
            }
        }
        boolean[] covered = new boolean[n];
        int curr = 0;
        for(int i =0;i<n;i++){
            curr += diff[i];
            covered[i] = curr >0;
        }
        int ans = 0;
        int i = 0;
        while(i<n){
            if(covered[i]){
                i++;
                continue;
            }
            int start = i;
            while(i<n && !covered[i]){
                i++;
            }
            int len = i -start;
            ans += (len+2)/3;
        }
        return ans;
    }
}
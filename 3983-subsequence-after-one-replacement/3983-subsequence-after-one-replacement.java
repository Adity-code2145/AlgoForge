class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length(),n = t.length();
        int[] left = new int[m];
        int[] right = new int[m];
        int j = 0;
        for(int i =0;i<m;i++){
            while(j< n && t.charAt(j)!=s.charAt(i)){
                j++;
            }
            if(j==n){
                left[i] = -1;
            } else{
                left[i] = j;
                j++;
            }
        }
        if(left[m-1]!=-1) return true;
        j = n-1;
        for(int i =m-1;i>=0;i--){
            while(j>=0 && t.charAt(j)!=s.charAt(i)){
                j--;
            }
            if(j<0){
                right[i] =-1;
            }else{
                right[i] = j;
                j--;
            }
        }
        for(int i =0;i<m;i++){
            int L = (i==0)?-1:left[i-1];
            int R = (i==m-1)?n :right[i+1];
            if((i==0 ||L !=-1)&& (i==m-1|| R!=-1)&& L+1<R) {
                return true;
            }
        }
        return false;
    }
}
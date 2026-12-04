class Solution {
    public int firstMatchingIndex(String s) {
        int left = 0;
        int right = s.length()-1;
        while(left<=right){
            if(s.charAt(left) != s.charAt(right)){
                left++;
                right--;
            }
            if(s.charAt(left) == s.charAt(right)){
                return left;
            }
        }
        return -1;
    }
}
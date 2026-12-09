class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[128][128]; 
        for(char[] m : mappings){
            map[m[0]][m[1]] = true;
        }

        int m = sub.length();
        int n = s.length();
        for(int i = 0;i+m<=n;i++){
            boolean mat = true;

            for(int j = 0;j<m;j++){
                char a = s.charAt(i+j);
                char b = sub.charAt(j);

                if(a!=b && !map[b][a]){
                    mat = false;
                    break;
                }
            }
            if(mat) return true;
        }
        return false;
    }
}
class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        StringBuilder ans = new StringBuilder();
        for(int i = 0;i<s.length();i++){
            if(!st.isEmpty() && Math.abs(st.peek()-s.charAt(i))==1){
                st.pop();
            }
            else if(!st.isEmpty() && ((st.peek() == 'a' && s.charAt(i)=='z') || (st.peek() == 'z' && s.charAt(i)=='a'))){
                    st.pop();
            }
            else {
                st.push(s.charAt(i));
            }
        }
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        return ans.reverse().toString();
    }
}
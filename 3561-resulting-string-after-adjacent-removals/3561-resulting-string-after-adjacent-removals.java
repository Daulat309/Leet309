class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        if(s.length()<2) return s;
        st.push(s.charAt(0));
        int i = 1;
        while(i<s.length()){
            if (!st.isEmpty() && (Math.abs(st.peek() - s.charAt(i)) == 1 ||
               (st.peek() == 'a' && s.charAt(i) == 'z') ||
               (st.peek() == 'z' && s.charAt(i) == 'a'))) {
               st.pop();
            }
            else st.push(s.charAt(i));
            i++;
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}
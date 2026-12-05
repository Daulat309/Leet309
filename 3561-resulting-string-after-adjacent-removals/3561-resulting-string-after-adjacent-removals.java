class Solution {
    public String resultingString(String s) {
        if(s.length()<2) return s;
        StringBuilder sb = new StringBuilder(s);
        int i = 1;
        while(i<sb.length()){
            if(Math.abs(sb.charAt(i)-sb.charAt(i-1))==1||((sb.charAt(i)=='a'&&sb.charAt(i-1)=='z')||(sb.charAt(i)=='z'&&sb.charAt(i-1)=='a'))){
                sb.deleteCharAt(i);
                sb.deleteCharAt(i-1);
                if(i!=1) i--;
            }
            else i++;
        }
        return sb.toString();
    }
}
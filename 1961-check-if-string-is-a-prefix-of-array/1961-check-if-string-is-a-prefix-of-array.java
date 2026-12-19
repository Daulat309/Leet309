class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        for(String str : words){
            for(int j = 0;j<str.length();j++){
                if(i==s.length()&&j==0) return true;
                if(i==s.length()) return false;
                if(s.charAt(i)!=str.charAt(j)) return false;
                i++;
            }
        }
        return i==s.length();
    }
}
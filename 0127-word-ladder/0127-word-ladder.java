class wd{
    String w;
    int cnt;

    wd(String w, int cnt){
        this.w = w;
        this.cnt = cnt;
    }
}
class Solution {
    public int ladderLength(String bw, String ew, List<String> wl) {
        Queue<wd> q = new ArrayDeque<>();
        HashSet<String> set = new HashSet<>();
        int res = Integer.MAX_VALUE;
        set.add(bw);
        for(String s : wl) set.add(s);

        q.offer(new wd(bw, 1));
        set.remove(bw);

        while(!q.isEmpty()){
            wd word = q.poll();
            String cur = word.w;
            if(cur.equals(ew)) return word.cnt;
            char[] c = cur.toCharArray();
            for(int i = 0;i<c.length;i++){
                char ch = c[i];
                for(int j = 'a';j<='z';j++){
                    c[i] = (char)j;
                    String s = new String(c);
                    if(set.contains(s)){
                        q.offer(new wd(s, word.cnt+1));
                        set.remove(s);
                    }
                }
                c[i] = ch;
            }
        }
        return 0;
    }
}
class Solution {
    public int trap(int[] ht) {
        int l = 0, r = ht.length-1;
        int lmx = 0, rmx = 0, wtr = 0;
        while(l<r){
            if(ht[l]>=ht[r]){
                if(rmx<=ht[r]){
                    rmx = ht[r];
                }
                else{
                    wtr += rmx-ht[r];
                }
                r--;
            }
            else{
                if(lmx<=ht[l]){
                    lmx = ht[l];
                }
                else{
                    wtr += lmx - ht[l];
                }
                l++;
            }
        }
        return wtr;
    }
}
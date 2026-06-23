class Solution {
    public int trap(int[] height) {
        int max = 0;
        int l = 0;
        int r = height.length-1;
        int rmax = height[r];
        int lmax = height[l];
        while(l < r){
            if(lmax < rmax){
                l++;
                lmax = Math.max(lmax,height[l]);
                max +=  lmax - height[l] ;
            }
            else{
                r--;
                rmax = Math.max(rmax,height[r]);
                max +=  rmax - height[r];
            }
        }
        return max;
    }
}

class Solution {
    public int maxArea(int[] h) {
        int max = 0;
        int mul = 1;
        int left = 0;
        int right = h.length-1;
        while(left < right){
        int min =h[left] > h[right] ? h[right] : h[left];
            int i = right - left;
            mul = min * i;
            max = Math.max(max,mul);
         if(h[left] > h[right]) right--; 
         else left++;
        }
        return max;
    }
}

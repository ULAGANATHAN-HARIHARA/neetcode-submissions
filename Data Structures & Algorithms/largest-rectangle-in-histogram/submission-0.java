class Solution {
    public int largestRectangleArea(int[] heights) {
        int max = 0;
        int n = heights.length;
        Stack<Integer> stack = new Stack<>();
    for(int i = 0;i <= n;i++){
        int h = (i == n) ? 0 : heights[i];
        while(!stack.isEmpty() && h < heights[stack.peek()]){
            int h1 = heights[stack.pop()];
            int width = stack.isEmpty() ? i:i - stack.peek() - 1;
            max = Math.max(max,h1 * width);
        }
        stack.push(i);
    }
    return max;
    }
}

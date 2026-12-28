class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        Stack<Integer> stack=new Stack<>();
        int ans=0;
        for(int i=0;i<=n;i++){
            int height=i==n?0:heights[i];
            while(!stack.isEmpty() && height<heights[stack.peek()]){
                int h=heights[stack.pop()];
                int left=stack.isEmpty()?-1:stack.peek();
                int width=i-left-1;
                ans=Math.max(ans,h*width);
            }
            stack.push(i);
        }
        return ans;
    }
}
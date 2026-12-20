class Solution {
    public int maxArea(int[] heights) {
        int max = 0;
        int left = 0, right = heights.length - 1;
        
        while(left < right){
            int w = Math.abs(right - left);
            int h = Math.min(heights[left], heights[right]);

            int area = h * w;

            max = Math.max(area, max); 

            if(heights[left] < heights[right]){
                left++;
            } else{
                right--;
            }
        }

        return max;
    }
}

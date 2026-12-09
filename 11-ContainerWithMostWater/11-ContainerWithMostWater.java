// Last updated: 09/12/2026, 17:26:56
class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int max = Integer.MIN_VALUE;
        //int smax = Integer.MIN_VALUE;

        int area = 0;

        while(left < right){
            int h = Math.min(height[left] , height[right]);
            area = h * (right - left);
            //left++ ;
            //right--;
            if(area > max) max = area;

            if(height[left] < height[right]) left++;
            else right--;
        }
        
        return max;
    }
}
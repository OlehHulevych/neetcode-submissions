class Solution {
    public int maxArea(int[] heights) {
        int max_area = 0;
        int i = 0;
        int j = heights.length-1;
        while(i<j){
            if(heights[i]<heights[j]){
                max_area = Math.max(max_area, heights[i]* (j-i));
                i++;
            }
            else{
                 max_area = Math.max(max_area, heights[j]* (j-i));
                 j--;
            }
            
        }
        return max_area;
    }
}

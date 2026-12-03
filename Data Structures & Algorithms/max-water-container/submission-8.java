class Solution {
    public int maxArea(int[] heights) {

        int maxArea = 0;
        int left = 0;
        int right = heights.length-1;
        int area = 0;


        while(left < right){
            area = (right-left) * Math.min(heights[left],heights[right]);

            if(heights[left]> heights[right]){
                right--;
            }else if(heights[left]<heights[right]){
                left++;
            }else{
                left++;
                right--;
            }
            maxArea =  Math.max(maxArea , area);

        }

        

        return maxArea;   
    }
}

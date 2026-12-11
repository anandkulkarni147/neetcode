class Solution {
    public int maxArea(int[] heights) {
        int res = 0;
        int i = 0;
        int j = heights.length-1;
        while (i < j) {
            if (heights[i] > heights[j]) {
                res = Math.max(res, heights[j]*(j-i));
                j--;
            } else {
                res = Math.max(res, heights[i]*(j-i));
                i++;
            }
        }
        return res;
    }
}

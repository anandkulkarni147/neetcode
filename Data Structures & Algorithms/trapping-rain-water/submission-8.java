class Solution {

    // 1. 2ptr left and right maximum Arrays
    // TC - O(n)
    // SC - O(n)

    // 2. space optimized left and right maxs
    // TC - O(N)
    // SC - O(1)

    // public int trap(int[] height) {
    //     int n = height.length;
    //     int [] leftMax = new int[n];
    //     int [] rightMax = new int[n];
    //     int res = 0;

    //     leftMax[0] = height[0];
    //     rightMax[n-1] = height[n-1];
    //     for (int i = 1; i < n; ++i) {
    //         leftMax[i] = Math.max(height[i], leftMax[i-1]);
    //     }
    //     for (int i = n-2; i >= 0; --i) {
    //         rightMax[i] = Math.max(height[i], rightMax[i+1]);
    //     }

    //     for (int i = 0; i < n; ++i) {
    //         res += Math.min(leftMax[i], rightMax[i]) - height[i];
    //     }
    //     return res;
    // }

    public int trap(int[] height) {
        int n = height.length;
        int leftMax = 0;
        int rightMax = 0;
        int res = 0;
        int i = 0;
        int j = n-1;

        while (i < j) {
            if (height[i] < height[j]) {
                leftMax = Math.max(leftMax, height[i]);
                res += leftMax - height[i];
                i++;
            } else {
                rightMax = Math.max(rightMax, height[j]);
                res += rightMax - height[j];
                j--;
            }
        }
        return res;
    }
}

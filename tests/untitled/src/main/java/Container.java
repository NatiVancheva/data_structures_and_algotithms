public class Container {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;

        while (left < right) {
            int currentHeight = Math.min(height[left], height[right]);
            int currentWidth = right - left;
            int currentArea = currentHeight * currentWidth;

            maxArea = Math.max(maxArea, currentArea);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }
    public static void main(String[] args) {
        Container solution = new Container();

        int[] height1 = {1,8,6,2,5,4,8,3,7};
        System.out.println("Container With Most Water:");
        System.out.println("Input: [1,8,6,2,5,4,8,3,7]");
        System.out.println("Output: " + solution.maxArea(height1));

        int[] height2 = {1,1};
        System.out.println("Input: [1,1]");
        System.out.println("Output: " + solution.maxArea(height2));

    }
}

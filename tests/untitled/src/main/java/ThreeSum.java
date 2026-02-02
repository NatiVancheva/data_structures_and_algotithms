import java.util.*;

public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> result = new HashSet<>();

        if (nums == null || nums.length < 3) {
            return new ArrayList<>(result);
        }

        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            Set<Integer> seen = new HashSet<>();

            for (int j = i + 1; j < nums.length; j++) {
                int complement = -nums[i] - nums[j];

                if (seen.contains(complement)) {
                    result.add(Arrays.asList(nums[i], complement, nums[j]));
                }
                seen.add(nums[j]);
            }
        }

        return new ArrayList<>(result);
    }

    public static void main(String[] args) {
        ThreeSum solution = new ThreeSum();

        System.out.println("3Sum:");

        int[] nums1 = {-1, 0, 1, 2, -1, -4};
        System.out.println("Input: [-1, 0, 1, 2, -1, -4]");
        System.out.println("Output: " + solution.threeSum(nums1));

        int[] nums2 = {0, 1, 1};
        System.out.println("Input: [0, 1, 1]");
        System.out.println("Output: " + solution.threeSum(nums2));
    }
}
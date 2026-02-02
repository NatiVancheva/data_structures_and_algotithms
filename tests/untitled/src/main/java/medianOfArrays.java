import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class medianOfArrays {

    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        List<Integer> list = new ArrayList<>();

        for (int n : nums1) list.add(n);
        for (int n : nums2) list.add(n);

        if (list.isEmpty()) return 0.0;

        Collections.sort(list);

        int size = list.size();

        if (size % 2 == 1) {
            return list.get(size / 2);
        } else {
            return (list.get(size / 2 - 1) + list.get(size / 2)) / 2.0;
        }
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 3};
        int[] nums2 = {2, 4};
        System.out.println(findMedianSortedArrays(nums1, nums2));
    }
}
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MedianOfArraysTest {

    @Test
    void findMedianSortedArrays_example1_returns2point5() {
        int[] nums1 = {1, 3};
        int[] nums2 = {2, 4};
        assertEquals(2.5, medianOfArrays.findMedianSortedArrays(nums1, nums2));
    }

    @Test
    void findMedianSortedArrays_singleElementEach_returns1point5() {
        int[] nums1 = {1};
        int[] nums2 = {2};
        assertEquals(1.5, medianOfArrays.findMedianSortedArrays(nums1, nums2));
    }

    @Test
    void findMedianSortedArrays_oneEmptyArray_returnsMedianOfOther() {
        int[] nums1 = {};
        int[] nums2 = {1, 2, 3};
        assertEquals(2.0, medianOfArrays.findMedianSortedArrays(nums1, nums2));
    }

    @Test
    void findMedianSortedArrays_bothEmpty_returns0() {
        int[] nums1 = {};
        int[] nums2 = {};
        assertEquals(0.0, medianOfArrays.findMedianSortedArrays(nums1, nums2));
    }

    @Test
    void findMedianSortedArrays_oddTotal_returnsMedian() {
        int[] nums1 = {1, 3, 5};
        int[] nums2 = {2, 4};
        assertEquals(3.0, medianOfArrays.findMedianSortedArrays(nums1, nums2));
    }

    @Test
    void findMedianSortedArrays_evenTotal_returnsMedian() {
        int[] nums1 = {1, 2};
        int[] nums2 = {3, 4, 5, 6};
        assertEquals(3.5, medianOfArrays.findMedianSortedArrays(nums1, nums2));
    }

    @Test
    void findMedianSortedArrays_unsortedArrays_returnsCorrectMedian() {
        int[] nums1 = {5, 1};
        int[] nums2 = {2, 3, 4};
        assertEquals(3.0, medianOfArrays.findMedianSortedArrays(nums1, nums2));
    }
}

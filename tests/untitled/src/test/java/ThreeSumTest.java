import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class ThreeSumTest {

    @Test
    void threeSum_example1_returnsCorrectTriplets() {
        ThreeSum ts = new ThreeSum();
        int[] nums = {-1, 0, 1, 2, -1, -4};
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(-1, -1, 2),
                Arrays.asList(-1, 0, 1)
        );
        List<List<Integer>> actual = ts.threeSum(nums);
        assertTrue(actual.containsAll(expected) && expected.containsAll(actual));
    }

    @Test
    void threeSum_example2_returnsEmpty() {
        ThreeSum ts = new ThreeSum();
        int[] nums = {0, 1, 1};
        List<List<Integer>> actual = ts.threeSum(nums);
        assertTrue(actual.isEmpty());
    }

    @Test
    void threeSum_emptyArray_returnsEmpty() {
        ThreeSum ts = new ThreeSum();
        int[] nums = {};
        List<List<Integer>> actual = ts.threeSum(nums);
        assertTrue(actual.isEmpty());
    }

    @Test
    void threeSum_lessThanThreeElements_returnsEmpty() {
        ThreeSum ts = new ThreeSum();
        int[] nums = {1, 2};
        List<List<Integer>> actual = ts.threeSum(nums);
        assertTrue(actual.isEmpty());
    }

    @Test
    void threeSum_allZeros_returnsSingleTriplet() {
        ThreeSum ts = new ThreeSum();
        int[] nums = {0, 0, 0, 0};
        List<List<Integer>> expected = Collections.singletonList(Arrays.asList(0, 0, 0));
        List<List<Integer>> actual = ts.threeSum(nums);
        assertEquals(expected, actual);
    }

    @Test
    void threeSum_multipleTriplets_returnsAllUnique() {
        ThreeSum ts = new ThreeSum();
        int[] nums = {-2, 0, 1, 1, 2};
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(-2, 0, 2),
                Arrays.asList(-2, 1, 1)
        );
        List<List<Integer>> actual = ts.threeSum(nums);
        assertTrue(actual.containsAll(expected) && expected.containsAll(actual));
    }
}

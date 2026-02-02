import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ThreeSumClosestTest {

    @Test
    void threeSumClosest_example1_returns2() {
        ThreeSumClosest tsc = new ThreeSumClosest();
        int[] nums = {-1, 2, 1, -4};
        int target = 1;
        assertEquals(2, tsc.threeSumClosest(nums, target));
    }

    @Test
    void threeSumClosest_exactTarget_returnsTarget() {
        ThreeSumClosest tsc = new ThreeSumClosest();
        int[] nums = {0, 1, 2};
        int target = 3;
        assertEquals(3, tsc.threeSumClosest(nums, target));
    }

    @Test
    void threeSumClosest_negativeNumbers_returnsClosest() {
        ThreeSumClosest tsc = new ThreeSumClosest();
        int[] nums = {-5, -2, -1, -3};
        int target = -6;
        assertEquals(-6, tsc.threeSumClosest(nums, target));
    }

    @Test
    void threeSumClosest_mixedNumbers_returnsClosest() {
        ThreeSumClosest tsc = new ThreeSumClosest();
        int[] nums = {1, 1, 1, 0};
        int target = 100;
        assertEquals(3, tsc.threeSumClosest(nums, target));
    }

    @Test
    void threeSumClosest_anotherCase_returnsClosest() {
        ThreeSumClosest tsc = new ThreeSumClosest();
        int[] nums = {1, 2, 5, 10, 11};
        int target = 12;
        assertEquals(13, tsc.threeSumClosest(nums, target));
    }

    @Test
    void threeSumClosest_smallArray_returnsSum() {
        ThreeSumClosest tsc = new ThreeSumClosest();
        int[] nums = {1, 1, 1};
        int target = 5;
        assertEquals(3, tsc.threeSumClosest(nums, target));
    }
}

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContainerTest {

    @Test
    void maxArea_example1_returns49() {
        Container container = new Container();
        int[] height = {1,8,6,2,5,4,8,3,7};
        assertEquals(49, container.maxArea(height));
    }

    @Test
    void maxArea_example2_returns1() {
        Container container = new Container();
        int[] height = {1,1};
        assertEquals(1, container.maxArea(height));
    }

    @Test
    void maxArea_decreasingHeights_returns6() {
        Container container = new Container();
        int[] height = {5,4,3,2,1};
        assertEquals(6, container.maxArea(height));
    }

    @Test
    void maxArea_increasingHeights_returns6() {
        Container container = new Container();
        int[] height = {1,2,3,4,5};
        assertEquals(6, container.maxArea(height));
    }

    @Test
    void maxArea_singleElement_returns0() {
        Container container = new Container();
        int[] height = {5};
        assertEquals(0, container.maxArea(height));
    }

    @Test
    void maxArea_twoElements_returnsCorrect() {
        Container container = new Container();
        int[] height = {2,3};
        assertEquals(2, container.maxArea(height));
    }

    @Test
    void maxArea_allSameHeight_returnsMaxArea() {
        Container container = new Container();
        int[] height = {4,4,4,4};
        assertEquals(12, container.maxArea(height));
    }
}


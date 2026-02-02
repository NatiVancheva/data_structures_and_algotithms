import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LongestCommonPrefixTest {

    @Test
    void longestCommonPrefix_example1_returnsFl() {
        LongestCommonPrefix lcp = new LongestCommonPrefix();
        String[] input = {"flower", "flow", "flight"};
        assertEquals("fl", lcp.longestCommonPrefix(input));
    }

    @Test
    void longestCommonPrefix_example2_returnsAp() {
        LongestCommonPrefix lcp = new LongestCommonPrefix();
        String[] input = {"apple", "ape", "april"};
        assertEquals("ap", lcp.longestCommonPrefix(input));
    }

    @Test
    void longestCommonPrefix_noCommon_returnsEmpty() {
        LongestCommonPrefix lcp = new LongestCommonPrefix();
        String[] input = {"dog", "cat", "bird"};
        assertEquals("", lcp.longestCommonPrefix(input));
    }

    @Test
    void longestCommonPrefix_singleString_returnsItself() {
        LongestCommonPrefix lcp = new LongestCommonPrefix();
        String[] input = {"alone"};
        assertEquals("alone", lcp.longestCommonPrefix(input));
    }

    @Test
    void longestCommonPrefix_emptyArray_returnsEmpty() {
        LongestCommonPrefix lcp = new LongestCommonPrefix();
        String[] input = {};
        assertEquals("", lcp.longestCommonPrefix(input));
    }

    @Test
    void longestCommonPrefix_arrayWithEmptyString_returnsEmpty() {
        LongestCommonPrefix lcp = new LongestCommonPrefix();
        String[] input = {"", "abc", "a"};
        assertEquals("", lcp.longestCommonPrefix(input));
    }

    @Test
    void longestCommonPrefix_allSameStrings_returnsFullString() {
        LongestCommonPrefix lcp = new LongestCommonPrefix();
        String[] input = {"same", "same", "same"};
        assertEquals("same", lcp.longestCommonPrefix(input));
    }
}

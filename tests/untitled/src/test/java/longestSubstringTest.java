import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LongestSubstringTest {

    @Test
    void lengthOfLongestSubstring_example1_returns3() {
        assertEquals(3, longestSubstring.lengthOfLongestSubstring("abcabcbb"));
    }

    @Test
    void lengthOfLongestSubstring_example2_returns1() {
        assertEquals(1, longestSubstring.lengthOfLongestSubstring("bbbbb"));
    }

    @Test
    void lengthOfLongestSubstring_example3_returns3() {
        assertEquals(3, longestSubstring.lengthOfLongestSubstring("pwwkew"));
    }

    @Test
    void lengthOfLongestSubstring_emptyString_returns0() {
        assertEquals(0, longestSubstring.lengthOfLongestSubstring(""));
    }

    @Test
    void lengthOfLongestSubstring_allUnique_returnsLength() {
        assertEquals(5, longestSubstring.lengthOfLongestSubstring("abcde"));
    }

    @Test
    void lengthOfLongestSubstring_allSame_returns1() {
        assertEquals(1, longestSubstring.lengthOfLongestSubstring("aaaaaa"));
    }

    @Test
    void lengthOfLongestSubstring_longString_returnsCorrect() {
        assertEquals(6, longestSubstring.lengthOfLongestSubstring("dvdfabcabc"));
    }
}

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IntegertoRomanTest {

    @Test
    void intToRoman_3_returnsIII() {
        IntegertoRoman converter = new IntegertoRoman();
        assertEquals("III", converter.intToRoman(3));
    }

    @Test
    void intToRoman_4_returnsIV() {
        IntegertoRoman converter = new IntegertoRoman();
        assertEquals("IV", converter.intToRoman(4));
    }

    @Test
    void intToRoman_9_returnsIX() {
        IntegertoRoman converter = new IntegertoRoman();
        assertEquals("IX", converter.intToRoman(9));
    }

    @Test
    void intToRoman_58_returnsLVIII() {
        IntegertoRoman converter = new IntegertoRoman();
        assertEquals("LVIII", converter.intToRoman(58));
    }

    @Test
    void intToRoman_1994_returnsMCMXCIV() {
        IntegertoRoman converter = new IntegertoRoman();
        assertEquals("MCMXCIV", converter.intToRoman(1994));
    }

    @Test
    void intToRoman_1_returnsI() {
        IntegertoRoman converter = new IntegertoRoman();
        assertEquals("I", converter.intToRoman(1));
    }

    @Test
    void intToRoman_3999_returnsMMMCMXCIX() {
        IntegertoRoman converter = new IntegertoRoman();
        assertEquals("MMMCMXCIX", converter.intToRoman(3999));
    }
}

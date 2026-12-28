//package cloud.dpgmedia;
//
//import cloud.dpgmedia.application.customExceptions.WishException;
//import cloud.dpgmedia.application.types.Wish;
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//
//public class WishUnitTest {
//
//    // Valid input tests
//    @Test
//    public void testValidInput_JustLetters() {
//        assertDoesNotThrow(() -> new Wish("Boat", 5));
//    }
//    @Test
//    public void testValidInput_Whitespace() {
//        assertDoesNotThrow(() -> new Wish("  Purple Socks    ", 7));
//    }
//
//    @Test
//    public void testValidInput_Numbers() {
//        assertDoesNotThrow(() -> new Wish("Playstation 5", 1));
//    }
//    @Test
//    public void testValidInput_DashAndUnderscore() {
//        assertDoesNotThrow(() -> new Wish("Power-Juicer_2", 1));
//    }
//
//    // Invalid input tests
//    @Test
//    public void testEmptyProductName()  {
//        assertThrows(WishException.class, () -> new Wish("", 1));
//    }
//    @Test
//    public void testNegativeQuantity() {
//        assertThrows(WishException.class, () -> new Wish("Boat", -1));
//    }
//    @Test
//    public void testZeroQuantity() {
//        assertThrows(WishException.class, () -> new Wish("Boat", 0));
//    }
//    @Test
//    public void testWeirdCharactersAtSignAndPlusMinusSign() {
//        assertThrows(WishException.class, () -> new Wish("@@@dpg±±media", 1));
//    }
//}

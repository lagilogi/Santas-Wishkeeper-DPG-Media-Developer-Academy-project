//package cloud.dpgmedia;
//
//import cloud.dpgmedia.application.customExceptions.WishException;
//import cloud.dpgmedia.primaryAdapter.types.WishDTO;
//import cloud.dpgmedia.secondaryAdapter.database.PostgresqlDB;
//import org.junit.jupiter.api.*;
//
//import java.sql.SQLException;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class PostgresqlDBTest {
//    private PostgresqlDB database;
//
//
//    @BeforeEach
//    void setUp() throws SQLException {
//        database = new PostgresqlDB();
//    }
//    @AfterEach
//    void tearDown() throws SQLException {
//        database.close();
//    }
//
//    // Valid input tests
//    @Test
//    public void testValidInput_JustLetters() {
//        WishDTO testWish = new WishDTO("Boat", 5);
//        assertDoesNotThrow(testWish::validateWish);
//    }
//
//    // Invalid input tests
//    @Test
//    public void testEmptyProductName()  {
//        WishDTO testWish = new WishDTO("", 1);
//        assertThrows(WishException.class, testWish::validateWish);
//    }
//}

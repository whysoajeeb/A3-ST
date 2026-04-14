import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PaymentServiceTest {

    PaymentService ps;

    @BeforeEach
    void setup() {
        ps = new PaymentService();
    }

    @Test
    @Order(1)
    @Tag("fast")
    void should_returnTrue_when_validAmount() {
        assertTrue(ps.processPayment(500));
    }

    @Test
    @Order(2)
    void should_throwException_when_amountIsZero() {
        assertThrows(IllegalArgumentException.class, () -> ps.processPayment(0));
    }

    @Test
    @Order(3)
    void should_returnFalse_when_amountTooLarge() {
        assertFalse(ps.processPayment(20000));
    }

    @Test
    @Order(4)
    void should_handleBoundary_when_amountIs9999() {
        assertTrue(ps.processPayment(9999));
    }
}
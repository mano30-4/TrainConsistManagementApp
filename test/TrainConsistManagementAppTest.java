import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TrainConsistManagementAppTest {

    @Test
    void testValidCapacity() throws InvalidCapacityException {
        PassengerBogie b = new PassengerBogie("AC", 50);
        assertEquals(50, b.capacity);
    }

    @Test
    void testInvalidCapacity() {
        Exception exception = assertThrows(
                InvalidCapacityException.class,
                () -> new PassengerBogie("Sleeper", 0)
        );

        assertEquals("Capacity must be greater than 0", exception.getMessage());
    }
}
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class TrainConsistManagementAppTest {

    @Test
    void testTotalCapacity() {

        List<Bogie> bogies = Arrays.asList(
                new Bogie("AC", 50),
                new Bogie("Sleeper", 70),
                new Bogie("General", 40)
        );

        int result = TrainConsistManagementApp.totalCapacity(bogies);

        // Expected = 160
        assertEquals(160, result);
    }
}
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import java.util.stream.Collectors;

class TrainConsistManagementAppTest {

    @Test
    void testLoopVsStreamResult() {

        List<Bogie> bogies = Arrays.asList(
                new Bogie("A", 40),
                new Bogie("B", 70),
                new Bogie("C", 80)
        );

        // Loop result
        List<Bogie> loopResult = new ArrayList<>();
        for (Bogie b : bogies) {
            if (b.capacity > 50) {
                loopResult.add(b);
            }
        }

        // Stream result
        List<Bogie> streamResult = bogies.stream()
                .filter(b -> b.capacity > 50)
                .collect(Collectors.toList());

        // Compare sizes
        assertEquals(loopResult.size(), streamResult.size());
    }
}
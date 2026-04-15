import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class TrainConsistManagementAppTest {

    @Test
    void testSafeTrain() {

        List<GoodsBogie> bogies = Arrays.asList(
                new GoodsBogie("Cylindrical", "Petroleum"),
                new GoodsBogie("Box", "Coal")
        );

        assertTrue(TrainConsistManagementApp.isTrainSafe(bogies));
    }

    @Test
    void testUnsafeTrain() {

        List<GoodsBogie> bogies = Arrays.asList(
                new GoodsBogie("Cylindrical", "Coal") // ❌ invalid
        );

        assertFalse(TrainConsistManagementApp.isTrainSafe(bogies));
    }
}
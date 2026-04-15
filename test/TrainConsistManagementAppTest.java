import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TrainConsistManagementAppTest {

    @Test
    void testValidInputs() {
        assertTrue(TrainConsistManagementApp.validateTrainId("TRN-1234"));
        assertTrue(TrainConsistManagementApp.validateCargoCode("PET-AB"));
    }

    @Test
    void testInvalidInputs() {
        assertFalse(TrainConsistManagementApp.validateTrainId("TRN-12"));
        assertFalse(TrainConsistManagementApp.validateCargoCode("PET-abc"));
    }
}
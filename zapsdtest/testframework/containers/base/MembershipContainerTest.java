package zapsdtest.testframework.containers.base;

import apsd.interfaces.containers.base.MembershipContainer;
import static org.junit.jupiter.api.Assertions.*;

public interface MembershipContainerTest<Data, Con extends MembershipContainer<Data>> extends ContainerTest<Con> {

    default void TestExists(Data element, boolean expectFound) {
        BeginTest("Exists");
        boolean result = ThisContainer().Exists(element);

        if (expectFound) {
            assertTrue(result, "Exists should return true for element: " + element);
        } else {
            assertFalse(result, "Exists should return false for element: " + element);
        }
        EndTest();
    }

    default void TestExistsNull(boolean expectFound) {
        BeginTest("ExistsNull");

        // Note: Some containers throw NullPointerException on Exists(null).
        // If your container specification forbids nulls entirely,
        // you might want to wrap this in a try-catch or expect an exception instead.
        try {
            boolean result = ThisContainer().Exists(null);

            if (expectFound) {
                assertTrue(result, "Exists should return true for null");
            } else {
                assertFalse(result, "Exists should return false for null");
            }
        } catch (NullPointerException e) {
            // If we expected it to be found, throwing an NPE is a failure.
            // If we expected it NOT to be found, some designs consider NPE a pass, others don't.
            // Assuming strictly safe containers:
            fail("Exists(null) threw NullPointerException. Container should handle null gracefully (return false).");
        }
        EndTest();
    }

}
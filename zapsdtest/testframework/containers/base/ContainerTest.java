package zapsdtest.testframework.containers.base;

import apsd.interfaces.containers.base.Container;
import apsd.classes.utilities.Natural;
import static org.junit.jupiter.api.Assertions.*;

public interface ContainerTest<Con extends Container> {

    Con ThisContainer();
    void BeginTest(String str);
    void EndTest();

    // RENAMED: 'edgeCase' -> 'expectDifference' just to be clearer
    default void TestSize(long expectedSize, boolean expectDifference) {
        BeginTest("Size");
        Natural size = ThisContainer().Size();
        assertNotNull(size, "Size() should not return null");

        if (expectDifference) {
            // Used when you want to ensure Size is NOT a specific number
            assertNotEquals(expectedSize, size.ToLong(), "Size should NOT be " + expectedSize);
        } else {
            // Used when you want to ensure Size IS a specific number
            assertEquals(expectedSize, size.ToLong(), "Size should be " + expectedSize);
        }
        EndTest();
    }

    // SIMPLIFIED: Removed the second parameter entirely.
    // If you want to test that it IS empty -> pass true.
    // If you want to test that it is NOT empty -> pass false.
    default void TestIsEmpty(boolean expectedEmpty) {
        BeginTest("IsEmpty");
        boolean actual = ThisContainer().IsEmpty();

        assertEquals(expectedEmpty, actual, "IsEmpty should be " + expectedEmpty);
        EndTest();
    }

    // Kept this exactly as you had it (it was perfect)
    default void TestSizeIsEmptyConsistency() {
        BeginTest("Size-IsEmpty Consistency");
        assertEquals(ThisContainer().Size().IsZero(), ThisContainer().IsEmpty(),
                "Size().IsZero() should equal IsEmpty()");
        EndTest();
    }
}
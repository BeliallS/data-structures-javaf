package zapsdtest.testframework.containers.collections;

import apsd.interfaces.containers.collections.Chain;
import apsd.classes.utilities.Natural;

// Assuming SetTest exists in your hierarchy (verifies Uniqueness)
import zapsdtest.testframework.containers.sequences.RemovableAtSequenceTest;

import static org.junit.jupiter.api.Assertions.*;

public interface ChainTest<Data, Con extends Chain<Data>> extends SetTest<Data, Con>, RemovableAtSequenceTest<Data, Con> {

    default void TestInsertIfAbsent(Data element, boolean shouldWork) {
        BeginTest("InsertIfAbsent");

        long initialSize = ThisContainer().Size().ToLong();
        boolean result = ThisContainer().InsertIfAbsent(element);

        if (shouldWork) {
            assertTrue(result, "InsertIfAbsent should return true for new element: " + element);
            assertEquals(initialSize + 1, ThisContainer().Size().ToLong(),
                    "Size should increase by 1");
            assertTrue(ThisContainer().Exists(element), "Element should exist after insertion");
        } else {
            assertFalse(result, "InsertIfAbsent should return false for existing element: " + element);
            assertEquals(initialSize, ThisContainer().Size().ToLong(),
                    "Size should not change when inserting duplicate");
        }
        EndTest();
    }

    default void TestRemoveOccurrences(Data element) {
        BeginTest("RemoveOccurrences");

        long initialSize = ThisContainer().Size().ToLong();
        boolean existed = ThisContainer().Exists(element);

        ThisContainer().RemoveOccurrences(element);

        long newSize = ThisContainer().Size().ToLong();

        // 1. Verify existence
        assertFalse(ThisContainer().Exists(element),
                "Element should strictly NOT exist after RemoveOccurrences");

        // 2. Verify size change
        if (existed) {
            assertTrue(newSize < initialSize, "Size should have decreased");
        } else {
            assertEquals(initialSize, newSize, "Size should not change if element wasn't there");
        }

        EndTest();
    }

    /**
     * Tests extracting a SubChain.
     * Note: This assumes 'from' and 'to' are INCLUSIVE indices (Closed Interval).
     * @param from Start Index
     * @param to End Index
     * @param expectInvalid If true, expects null (e.g. out of bounds).
     */
    default void TestSubChain(Natural from, Natural to, boolean expectInvalid) {
        BeginTest("SubChain");

        Chain<Data> subChain = ThisContainer().SubChain(from, to);

        if (expectInvalid) {
            assertNull(subChain, "SubChain should return null for invalid range (" + from + " to " + to + ")");
        } else {
            assertNotNull(subChain, "SubChain should not return null for valid range");

            // Calculate expected size (Assuming Inclusive-Inclusive: To - From + 1)
            long expectedSize = to.ToLong() - from.ToLong() + 1;

            assertEquals(expectedSize, subChain.Size().ToLong(),
                    String.format("SubChain size incorrect. Range [%s, %s] should yield size %d", from, to, expectedSize));

            assertTrue(subChain.Size().ToLong() <= ThisContainer().Size().ToLong(),
                    "SubChain cannot be larger than the original container");

            // Optional: Verify that the subchain is NOT just a reference to the old one, but a new one (Deep vs Shallow)
            // assertNotSame(ThisContainer(), subChain, "SubChain should likely return a new container instance");
        }
        EndTest();
    }

}
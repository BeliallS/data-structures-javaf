package zapsdtest.testframework.containers.sequences;

import apsd.interfaces.containers.sequences.SortedSequence;
import apsd.classes.utilities.Natural;

import zapsdtest.testframework.containers.base.SortedIterableContainerTest;

import static org.junit.jupiter.api.Assertions.*;

public interface SortedSequenceTest<Data extends Comparable<? super Data>, Con extends SortedSequence<Data>>
        extends SequenceTest<Data, Con>, SortedIterableContainerTest<Data, Con> {

    /**
     * Tests searching in a sorted sequence (often Binary Search).
     * @param element The element to look for.
     * @param expectFound True if we expect a result, False if we expect null.
     * @param expectedPosition Optional: The exact index we expect. Pass null to skip index verification.
     */
    default void TestSearchInSortedSequence(Data element, boolean expectFound, Natural expectedPosition) {
        BeginTest("SearchInSortedSequence");

        Natural position = ThisContainer().Search(element);

        if (expectFound) {
            assertNotNull(position, "Search should find element in sorted sequence");

            // 1. Position Verification (Optional)
            if (expectedPosition != null) {
                assertEquals(expectedPosition.ToLong(), position.ToLong(),
                        "Search returned index " + position + " but expected " + expectedPosition);
            }

            // 2. Content Verification (Sanity Check)
            // Ensure the element at that index is actually equal to what we searched for
            Data actualData = ThisContainer().GetAt(position);
            assertEquals(0, actualData.compareTo(element),
                    "Search returned an index, but the element at that index does not match the target");

        } else {
            assertNull(position, "Search should return null for non-existent element: " + element);
        }
        EndTest();
    }

    /**
     * New Test: Verifies sorting using Random Access (Index) rather than Iterators.
     * For Array-based sorted lists, this is often the 'native' way to check order.
     */
    default void TestIndexBasedSortedOrder() {
        BeginTest("IndexBasedSortedOrder");
        long size = ThisContainer().Size().ToLong();

        // We only need to check up to Size - 2, comparing i with i+1
        for (long i = 0; i < size - 1; i++) {
            Data current = ThisContainer().GetAt(Natural.Of(i));
            Data next = ThisContainer().GetAt(Natural.Of(i + 1));

            assertTrue(current.compareTo(next) <= 0,
                    String.format("Sorting violation at indices %d and %d: %s > %s", i, i+1, current, next));
        }
        EndTest();
    }

}
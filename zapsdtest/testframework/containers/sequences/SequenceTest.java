package zapsdtest.testframework.containers.sequences;

import apsd.interfaces.containers.sequences.Sequence;
import apsd.classes.utilities.Natural;
import zapsdtest.testframework.containers.base.IterableContainerTest;

import static org.junit.jupiter.api.Assertions.*;

public interface SequenceTest<Data, Con extends Sequence<Data>>
        extends IterableContainerTest<Data, Con> {

    /**
     * Tests retrieving an element at a specific index.
     * @param position Index to retrieve.
     * @param expectedElement Element expected at that index.
     * @param expectException If true, expects IndexOutOfBoundsException.
     */
    default void TestGetAt(Natural position, Data expectedElement, boolean expectException) {
        BeginTest("GetAt");
        if (expectException) {
            assertThrows(IndexOutOfBoundsException.class, () -> ThisContainer().GetAt(position),
                    "GetAt should throw IndexOutOfBoundsException for invalid position: " + position);
        } else {
            Data element = ThisContainer().GetAt(position);
            assertEquals(expectedElement, element,
                    "GetAt(" + position + ") returned the wrong element");
        }
        EndTest();
    }

    default void TestGetFirst(Data expectedElement, boolean expectException) {
        BeginTest("GetFirst");
        if (expectException) {
            assertThrows(IndexOutOfBoundsException.class, () -> ThisContainer().GetFirst(),
                    "GetFirst should throw exception when sequence is empty");
        } else {
            Data first = ThisContainer().GetFirst();
            assertEquals(expectedElement, first, "GetFirst should return the head element");
        }
        EndTest();
    }

    default void TestGetLast(Data expectedElement, boolean expectException) {
        BeginTest("GetLast");
        if (expectException) {
            assertThrows(IndexOutOfBoundsException.class, () -> ThisContainer().GetLast(),
                    "GetLast should throw exception when sequence is empty");
        } else {
            Data last = ThisContainer().GetLast();
            assertEquals(expectedElement, last, "GetLast should return the tail element");
        }
        EndTest();
    }

    default void TestSearch(Data element, Natural expectedPosition) {
        BeginTest("Search");
        Natural position = ThisContainer().Search(element);

        // Depending on spec, Search might return null if not found, or throw.
        // Assuming strict return of Natural implies found.
        assertNotNull(position, "Search should return a position for existing element: " + element);

        assertEquals(expectedPosition, position,
                "Search returned incorrect index for element " + element);
        EndTest();
    }

    // Renamed 'edgeCase' to 'expectValid' because 'true' meant 'it works'
    default void TestIsInBound(Natural position, boolean expectValid) {
        BeginTest("IsInBound");
        boolean result = ThisContainer().IsInBound(position);

        if (expectValid) {
            assertTrue(result, "IsInBound should return true for valid position " + position);
        } else {
            assertFalse(result, "IsInBound should return false for invalid position " + position);
        }
        EndTest();
    }

    default void TestExcIfOutOfBound(Natural position, boolean expectException) {
        BeginTest("ExcIfOutOfBound");
        if (expectException) {
            assertThrows(IndexOutOfBoundsException.class,
                    () -> ThisContainer().ExcIfOutOfBound(position),
                    "ExcIfOutOfBound should throw exception for invalid position " + position);
        } else {
            long index = ThisContainer().ExcIfOutOfBound(position);
            assertEquals(position.ToLong(), index,
                    "ExcIfOutOfBound should return the primitive long index for valid position");
        }
        EndTest();
    }

    default void TestSubSequence(Natural from, Natural to, boolean expectException) {
        BeginTest("SubSequence");

        Sequence<Data> subSequence = ThisContainer().SubSequence(from, to);

        if (expectException) {
            assertNull(subSequence, "SubSequence should return null for invalid range [" + from + ", " + to + "]");
        } else {
            assertNotNull(subSequence, "SubSequence should not return null for valid range");

            // 1. Precise Size Check
            long expectedSize = to.ToLong() - from.ToLong() + 1;
            assertEquals(expectedSize, subSequence.Size().ToLong(),
                    "SubSequence has incorrect size");

            // 2. Content Mapping Verification (Your original loop was great!)
            // Note: We create local copies of indices so we don't modify parameters if Natural is mutable
            Natural currentSubIdx = Natural.ZERO;
            Natural currentOrigIdx = from;

            while(currentOrigIdx.compareTo(to) <= 0) {
                Data subVal = subSequence.GetAt(currentSubIdx);
                Data origVal = ThisContainer().GetAt(currentOrigIdx);

                assertEquals(origVal, subVal,
                        String.format("Content mismatch: SubSequence[%s] should equal Original[%s]", currentSubIdx, currentOrigIdx));

                currentSubIdx = currentSubIdx.Increment();
                currentOrigIdx = currentOrigIdx.Increment();
            }
        }
        EndTest();
    }
}
package zapsdtest.testframework.containers.collections;

import apsd.interfaces.containers.collections.List;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.iterators.ForwardIterator;

import zapsdtest.testframework.containers.sequences.MutableSequenceTest;
import zapsdtest.testframework.containers.sequences.InsertableAtSequenceTest;

import static org.junit.jupiter.api.Assertions.*;

public interface ListTest<Data, Con extends List<Data>> extends
        ChainTest<Data, Con>,
        MutableSequenceTest<Data, Con>,
        InsertableAtSequenceTest<Data, Con> {

    /**
     * Tests extracting a SubList (Sequence Slice).
     * @param from Start index (Inclusive).
     * @param to End index (Inclusive).
     * @param expectInvalid If true, expects null/exception.
     */
    default void TestSubList(Natural from, Natural to, boolean expectInvalid) {
        BeginTest("SubList");

        List<Data> subList = ThisContainer().SubList(from, to);

        if (expectInvalid) {
            assertNull(subList, "SubList should return null for invalid range (" + from + "-" + to + ")");
        } else {
            assertNotNull(subList, "SubList should not return null for valid range");

            long expectedSize = to.ToLong() - from.ToLong() + 1;

            // FIX: Assertion message now says "should be" instead of "should not be"
            assertEquals(expectedSize, subList.Size().ToLong(),
                    "SubList size is incorrect. Expected: " + expectedSize);

            assertTrue(subList.Size().ToLong() <= ThisContainer().Size().ToLong(),
                    "SubList cannot be larger than original list");

            // --- NEW: Content Verification ---
            // We must verify that SubList[0] == Original[from], SubList[1] == Original[from+1], etc.

            // Since 'List' usually implies efficient indexing or iteration:
            ForwardIterator<Data> subIt = subList.FIterator();
            long originalIndex = from.ToLong();

            // Note: This assumes your 'List' interface has a Get(index) method
            // inherited from Sequence/Indexable. If not, you would need two iterators.
            while(subIt.IsValid()) {
                Data subData = subIt.GetCurrent();

                // Assuming 'Get(Natural index)' exists via MutableSequenceTest hierarchy
                Data originalData = ThisContainer().GetAt(Natural.Of(originalIndex));

                assertEquals(originalData, subData,
                        "Content mismatch at SubList offset " + (originalIndex - from.ToLong()));

                subIt.Next();
                originalIndex++;
            }
        }
        EndTest();
    }

}
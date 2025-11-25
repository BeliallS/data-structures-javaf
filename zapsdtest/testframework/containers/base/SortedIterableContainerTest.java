package zapsdtest.testframework.containers.base;

import apsd.interfaces.containers.base.SortedIterableContainer;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.BackwardIterator;

import static org.junit.jupiter.api.Assertions.*;

public interface SortedIterableContainerTest<Data extends Comparable<? super Data>, Con extends SortedIterableContainer<Data>> extends IterableContainerTest<Data, Con> {

    default void TestSortedOrder() {
        BeginTest("SortedOrder (Ascending)");
        ForwardIterator<Data> iterator = ThisContainer().FIterator();

        Data previous = null;
        boolean isFirst = true;

        while (iterator.IsValid()) {
            Data current = iterator.GetCurrent();

            // We skip nulls in comparison logic or handle them based on specific container policy.
            // Assuming non-null data for Comparable safety:
            if (current != null) {
                if (!isFirst && previous != null) {
                    // Assert: Previous <= Current
                    assertTrue(previous.compareTo(current) <= 0,
                            String.format("Sorting violation: %s should be <= %s", previous, current));
                }
                previous = current;
                isFirst = false;
            }
            iterator.Next();
        }
        EndTest();
    }

    /**
     * New Test: Verifies that the Backward Iterator yields elements
     * in descending order (Largest -> Smallest).
     */
    default void TestReverseSortedOrder() {
        BeginTest("SortedOrder (Descending/Reverse)");
        BackwardIterator<Data> iterator = ThisContainer().BIterator();

        Data previous = null; // In reverse, this is the "larger" number seen previously
        boolean isFirst = true;

        while (iterator.IsValid()) {
            Data current = iterator.GetCurrent();

            if (current != null) {
                if (!isFirst && previous != null) {
                    // Assert: Previous >= Current (Since we are going backwards)
                    assertTrue(previous.compareTo(current) >= 0,
                            String.format("Reverse sorting violation: %s should be >= %s", previous, current));
                }
                previous = current;
                isFirst = false;
            }
            iterator.Prev();
        }
        EndTest();
    }

}
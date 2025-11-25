package zapsdtest.testframework.containers.base;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.MutableIterableContainer;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;

import static org.junit.jupiter.api.Assertions.*;

public interface MutableIterableContainerTest<Data, Con extends MutableIterableContainer<Data>> extends IterableContainerTest<Data, Con> {

    /**
     * Tests navigating forward and updating an element.
     * @param steps Number of steps to move from Head.
     * @param expectedOldElement The element we expect to find at that position (Sanity Check).
     * @param newElement The new value to set.
     * @param expectInvalid If true, asserts that the iterator is invalid immediately (e.g. empty container).
     */
    default void TestSetCurrentForward(long steps, Data expectedOldElement, Data newElement, boolean expectInvalid) {
        BeginTest("SetCurrentForward");
        MutableForwardIterator<Data> iterator = ThisContainer().FIterator();

        if (expectInvalid) {
            assertFalse(iterator.IsValid(), "Iterator should be invalid (e.g. empty container)");
        } else {
            assertTrue(iterator.IsValid(), "Iterator should start valid");

            // Navigate
            iterator.Next(Natural.Of(steps));
            assertTrue(iterator.IsValid(),
                    "Iterator became invalid after moving " + steps + " steps. Index out of bounds?");

            // 1. Verify we are at the correct spot before touching anything
            Data actualOld = iterator.GetCurrent();
            assertEquals(expectedOldElement, actualOld,
                    String.format("Pre-mutation check failed: Expected to be at '%s' but found '%s'", expectedOldElement, actualOld));

            // 2. Mutate
            iterator.SetCurrent(newElement);

            // 3. Verify Mutation
            assertEquals(newElement, iterator.GetCurrent(),
                    String.format("Post-mutation check failed: Element should be '%s' but was '%s'", newElement, iterator.GetCurrent()));
        }
        EndTest();
    }

    /**
     * Tests navigating backward and updating an element.
     * @param steps Number of steps to move from Tail.
     */
    default void TestSetCurrentBackward(long steps, Data expectedOldElement, Data newElement, boolean expectInvalid) {
        BeginTest("SetCurrentBackward");
        MutableBackwardIterator<Data> iterator = ThisContainer().BIterator();

        if (expectInvalid) {
            assertFalse(iterator.IsValid(), "Iterator should be invalid (e.g. empty container)");
        } else {
            assertTrue(iterator.IsValid(), "Iterator should start valid");

            // Navigate
            iterator.Prev(Natural.Of(steps));
            assertTrue(iterator.IsValid(),
                    "Iterator became invalid after moving " + steps + " steps backwards.");

            // 1. Verify we are at the correct spot
            Data actualOld = iterator.GetCurrent();
            assertEquals(expectedOldElement, actualOld,
                    String.format("Pre-mutation check failed: Expected to be at '%s' but found '%s'", expectedOldElement, actualOld));

            // 2. Mutate
            iterator.SetCurrent(newElement);

            // 3. Verify Mutation
            assertEquals(newElement, iterator.GetCurrent(),
                    String.format("Post-mutation check failed: Element should be '%s' but was '%s'", newElement, iterator.GetCurrent()));
        }
        EndTest();
    }

}
package zapsdtest.testframework.containers.base;

import apsd.interfaces.containers.base.IterableContainer;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.BackwardIterator;

import static org.junit.jupiter.api.Assertions.*;

public interface IterableContainerTest<Data, Con extends IterableContainer<Data>> extends TraversableContainerTest<Data, Con> {

    default void TestFIterator() {
        BeginTest("FIterator");
        ForwardIterator<Data> iterator = ThisContainer().FIterator();
        assertNotNull(iterator, "FIterator should return a non-null ForwardIterator");
        // Optional: Check if initial validity matches container emptiness
        assertEquals(!ThisContainer().IsEmpty(), iterator.IsValid(),
                "Iterator validity should match container state (Valid if not empty)");
        EndTest();
    }

    default void TestBIterator() {
        BeginTest("BIterator");
        BackwardIterator<Data> iterator = ThisContainer().BIterator();
        assertNotNull(iterator, "BIterator should return a non-null BackwardIterator");
        assertEquals(!ThisContainer().IsEmpty(), iterator.IsValid(),
                "Iterator validity should match container state");
        EndTest();
    }

    default void TestIsEqualSelf() {
        BeginTest("IsEqualSelf (Reflexivity)");
        boolean result = ThisContainer().IsEqual(ThisContainer());
        assertTrue(result, "Container should be equal to itself");
        EndTest();
    }

    default void TestIsEqual(IterableContainer<Data> otherContainer, boolean shouldWork) {
        BeginTest("IsEqual");
        boolean result = ThisContainer().IsEqual(otherContainer);
        if (shouldWork) {
            assertTrue(result, "IsEqual should return true");
        } else {
            assertFalse(result, "IsEqual should return false");
        }
        EndTest();
    }

    // Renamed 'edgeCase' to 'expectEmpty' for clarity
    default void TestForwardIteration(boolean canBeNull, boolean expectEmpty) {
        BeginTest("ForwardIteration");
        ForwardIterator<Data> iterator = ThisContainer().FIterator();

        if (expectEmpty) {
            assertFalse(iterator.IsValid(), "Iterator should be invalid for empty container");
        } else {
            // Guard: If we don't expect empty, assert it starts valid
            assertTrue(iterator.IsValid(), "Iterator should be valid initially");

            long count = 0;
            while (iterator.IsValid()) {
                if (!canBeNull) {
                    assertNotNull(iterator.GetCurrent(), "Iterated element should not be null");
                }
                iterator.Next();
                count++;
            }

            assertEquals(ThisContainer().Size().ToLong(), count,
                    "Should iterate over exactly Size() elements forwards");

            // Critical check: Ensure iterator stopped because it is truly finished
            assertFalse(iterator.IsValid(), "Iterator should be invalid after full traversal");
        }
        EndTest();
    }

    default void TestBackwardIteration(boolean canBeNull, boolean expectEmpty) {
        BeginTest("BackwardIteration");
        BackwardIterator<Data> iterator = ThisContainer().BIterator();

        if (expectEmpty) {
            assertFalse(iterator.IsValid(), "Iterator should be invalid for empty container");
        } else {
            assertTrue(iterator.IsValid(), "Iterator should be valid initially");

            long count = 0;
            while (iterator.IsValid()) {
                if (!canBeNull) {
                    assertNotNull(iterator.GetCurrent(), "Iterated element should not be null");
                }
                iterator.Prev();
                count++;
            }

            // FIXED: Error message now says "backwards"
            assertEquals(ThisContainer().Size().ToLong(), count,
                    "Should iterate over exactly Size() elements backwards");

            // Critical check
            assertFalse(iterator.IsValid(), "Iterator should be invalid after full traversal");
        }
        EndTest();
    }

}
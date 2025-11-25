package zapsdtest.testframework.containers.base;

import apsd.interfaces.containers.base.RemovableContainer;
import apsd.interfaces.containers.base.TraversableContainer;

import static org.junit.jupiter.api.Assertions.*;

public interface RemovableContainerTest<Data, Con extends RemovableContainer<Data>> extends ContainerTest<Con> {

    /**
     * Tests removing a single element.
     * @param element The element to remove.
     * @param expectChange If true, we expect the element to exist and be removed.
     */
    default void TestRemove(Data element, boolean expectChange) {
        BeginTest("Remove");

        // GUARD: If we expect a change, the element usually implies it should exist first.
        // (Optional: depends on strictness of your test setup)
        if (expectChange && ThisContainer().IsEmpty()) {
            fail("TEST SETUP ERROR: Cannot expect Remove to succeed on an empty container.");
        }

        long initialSize = ThisContainer().Size().ToLong();
        boolean result = ThisContainer().Remove(element);

        if (expectChange) {
            assertTrue(result, "Remove should return true when removing existing element: " + element);
            assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                    "Size should decrease by exactly 1 after Remove");

            // CRITICAL: Verification that the element is actually gone (or count reduced)
            // Note: If duplicates are allowed, Exists might still be true.
            // If duplicates are NOT allowed, we can assert:
            // assertFalse(ThisContainer().Exists(element), "Element should no longer exist");

        } else {
            assertFalse(result, "Remove should return false for non-existent element: " + element);
            assertEquals(initialSize, ThisContainer().Size().ToLong(),
                    "Size should not change after failed Remove");
        }
        EndTest();
    }

    default void TestRemoveAll(TraversableContainer<Data> otherContainer, boolean expectChange) {
        BeginTest("RemoveAll");

        if (expectChange && otherContainer.IsEmpty()) {
            fail("TEST SETUP ERROR: RemoveAll cannot result in change if input list is empty.");
        }

        long initialSize = ThisContainer().Size().ToLong();
        boolean result = ThisContainer().RemoveAll(otherContainer);

        if (expectChange) {
            assertTrue(result, "RemoveAll should return true if any elements were removed");
            assertTrue(ThisContainer().Size().ToLong() < initialSize,
                    "Size should decrease after successful RemoveAll");
        } else {
            assertFalse(result, "RemoveAll should return false (no elements matched)");
            assertEquals(initialSize, ThisContainer().Size().ToLong(),
                    "Size should not change after failed RemoveAll");
        }
        EndTest();
    }

    default void TestRemoveSome(TraversableContainer<Data> otherContainer, boolean expectChange) {
        BeginTest("RemoveSome");

        if (expectChange && otherContainer.IsEmpty()) {
            fail("TEST SETUP ERROR: RemoveSome cannot result in change if input list is empty.");
        }

        long initialSize = ThisContainer().Size().ToLong();
        boolean result = ThisContainer().RemoveSome(otherContainer);

        if (expectChange) {
            assertTrue(result, "RemoveSome should return true if any elements were removed");
            assertTrue(ThisContainer().Size().ToLong() < initialSize,
                    "Size should decrease after successful RemoveSome");
        } else {
            assertFalse(result, "RemoveSome should return false");
            assertEquals(initialSize, ThisContainer().Size().ToLong(),
                    "Size should not change after failed RemoveSome");
        }
        EndTest();
    }
}
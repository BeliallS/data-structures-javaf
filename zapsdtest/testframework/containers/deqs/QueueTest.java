package zapsdtest.testframework.containers.deqs;

import apsd.interfaces.containers.deqs.Queue;
import zapsdtest.testframework.containers.base.ClearableContainerTest;
import zapsdtest.testframework.containers.base.InsertableContainerTest; // Assuming Enqueue satisfies Insert behavior

import static org.junit.jupiter.api.Assertions.*;

public interface QueueTest<Data, Con extends Queue<Data>> extends ClearableContainerTest<Con>, InsertableContainerTest<Data, Con> {

    default void TestHead(Data expectedElement) {
        BeginTest("Head (Peek)");

        if (ThisContainer().IsEmpty() && expectedElement != null) {
            // Depending on your implementation, Head() on empty might throw exception or return null.
            // If we expect an element, the queue shouldn't be empty.
            fail("Setup Error: Cannot expect '" + expectedElement + "' from an empty queue.");
        }

        Data head = ThisContainer().Head();
        assertEquals(expectedElement, head, "Head() should return the front element without removing it");

        EndTest();
    }

    default void TestEnqueue(Data element) {
        BeginTest("Enqueue");
        long initialSize = ThisContainer().Size().ToLong();
        boolean wasEmpty = ThisContainer().IsEmpty();

        ThisContainer().Enqueue(element);

        assertEquals(initialSize + 1, ThisContainer().Size().ToLong(),
                "Size should increase by 1 after Enqueue");

        // Semantic Check: If the queue was empty, the new element MUST be the Head.
        if (wasEmpty) {
            assertEquals(element, ThisContainer().Head(),
                    "Enqueue on empty queue must verify that the new element is at the Head");
        }
        EndTest();
    }

    default void TestDequeue(boolean expectEmpty) {
        BeginTest("Dequeue");
        long initialSize = ThisContainer().Size().ToLong();

        if (expectEmpty) {
            if (!ThisContainer().IsEmpty()) {
                fail("Setup Error: TestDequeue called with expectEmpty=true, but container was not empty.");
            }
            // Expectation: Should handle empty dequeue gracefully (or throw, depending on spec)
            try {
                ThisContainer().Dequeue();
                assertEquals(0, ThisContainer().Size().ToLong(), "Size should remain 0");
            } catch (Exception e) {
                // If your API throws on empty dequeue, catch and pass here.
                // If it is supposed to be safe, fail here.
            }
        } else {
            // Standard Case
            // 1. Peek at what should be removed
            Data expectedRemoved = ThisContainer().Head();

            // 2. Remove
            ThisContainer().Dequeue();

            // 3. Verify Size
            assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                    "Size should decrease by 1 after Dequeue");

            // 4. Verify Head Changed (unless size is now 0)
            if (!ThisContainer().IsEmpty()) {
                assertNotEquals(expectedRemoved, ThisContainer().Head(),
                        "Head should change after Dequeue (assuming unique elements)");
            }
        }
        EndTest();
    }

    default void TestHeadNDequeue(Data expectedElement, boolean expectEmpty) {
        BeginTest("HeadNDequeue (Poll)");
        long initialSize = ThisContainer().Size().ToLong();

        if (expectEmpty) {
            // Expecting null or specific empty behavior
            Data result = ThisContainer().HeadNDequeue();
            assertNull(result, "HeadNDequeue on empty should usually return null");
            assertEquals(0, ThisContainer().Size().ToLong(), "Size should remain 0");
        } else {
            Data popped = ThisContainer().HeadNDequeue();

            assertEquals(expectedElement, popped, "HeadNDequeue returned the wrong element");
            assertEquals(initialSize - 1, ThisContainer().Size().ToLong(), "Size should decrease by 1");
        }
        EndTest();
    }

    /**
     * New Test: Verifies the First-In-First-Out property.
     * Requires a fresh container or explicit setup.
     */
    default void TestFIFOProperties(Data first, Data second) {
        BeginTest("FIFO Order Verification");

        ThisContainer().Clear();

        // 1. In
        ThisContainer().Enqueue(first);
        ThisContainer().Enqueue(second);

        // 2. Peek
        assertEquals(first, ThisContainer().Head(), "Head should be the first element added");

        // 3. Out (First)
        Data out1 = ThisContainer().HeadNDequeue();
        assertEquals(first, out1, "First element out should be the first element in");

        // 4. Peek Next
        assertEquals(second, ThisContainer().Head(), "New Head should be the second element");

        // 5. Out (Second)
        Data out2 = ThisContainer().HeadNDequeue();
        assertEquals(second, out2, "Second element out should be the second element in");

        assertTrue(ThisContainer().IsEmpty(), "Queue should be empty after removing all elements");
        EndTest();
    }

}
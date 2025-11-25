package zapsdtest.simpletest.apsd.classes.containers.deqs.generic;

import org.junit.jupiter.api.*;

abstract public class WQueueITest extends WQueueTest<Long> {

    @Override
    public void NewNonEmptyContainer() {
        // Setup Phase
        NewEmptyContainer();

        // Sequence:
        // Enqueue(4) -> [4]
        // Insert(0)  -> [4, 0]   (Assuming Insert behaves like Enqueue)
        // Enqueue(3) -> [4, 0, 3]
        // Insert(1)  -> [4, 0, 3, 1]
        // Enqueue(2) -> [4, 0, 3, 1, 2]

        TestEnqueue(4L);
        TestInsert(0L, true);
        TestEnqueue(3L);
        TestInsert(1L, true);
        TestEnqueue(2L);

        TestSize(5, false);
    }

    @Nested
    @DisplayName("Queue Basics")
    public class QueueBasics {

        @Test
        @DisplayName("Check starting from an Empty Queue")
        public void Empty() {
            NewEmptyContainer();

            // Access on Empty
            TestHead(null); // Assuming null return on empty

            // Removal on Empty
            TestDequeue(true);            // expectEmpty = true
            TestHeadNDequeue(null, true); // expectEmpty = true

            TestSize(0, false);
        }

        @Test
        @DisplayName("Check starting from a NonEmpty Queue")
        public void NonEmpty() {
            // Initial State: [4, 0, 3, 1, 2] (Head is 4)
            NewNonEmptyContainer();

            TestSize(5, false);

            // 1. Poll (HeadNDequeue)
            // Removes '4'. State: [0, 3, 1, 2]
            TestHeadNDequeue(4L, false);

            // 2. Peek
            TestHead(0L);

            // 3. Enqueue
            TestEnqueue(5L); // State: [0, 3, 1, 2, 5]
            TestEnqueue(6L); // State: [0, 3, 1, 2, 5, 6]

            // Head should still be 0
            TestHead(0L);

            // 4. Poll '0'
            // State: [3, 1, 2, 5, 6]
            TestHeadNDequeue(0L, false);

            // 5. Dequeue (Void remove)
            // Removes '3'. State: [1, 2, 5, 6]
            TestDequeue(false);

            // 6. Verify New Head
            TestHead(1L);

            TestClear();
            TestHeadNDequeue(null, true);
        }
    }
}
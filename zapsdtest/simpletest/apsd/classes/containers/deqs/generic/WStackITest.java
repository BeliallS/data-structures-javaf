package zapsdtest.simpletest.apsd.classes.containers.deqs.generic;

import org.junit.jupiter.api.*;

abstract public class WStackITest extends WStackTest<Long> {

    @Override
    public void NewNonEmptyContainer() {
        NewEmptyContainer();

        // Construction Sequence (Assuming Insert == Push):
        // 1. Insert(4) -> [4]
        // 2. Push(0)   -> [0, 4]      (0 is Top)
        // 3. Insert(3) -> [3, 0, 4]   (3 is Top)
        // 4. Push(1)   -> [1, 3, 0, 4]
        // 5. Insert(2) -> [2, 1, 3, 0, 4]

        TestInsert(4L, true);
        TestPush(0L);
        TestInsert(3L, true);
        TestPush(1L);
        TestInsert(2L, true);

        TestSize(5, false);
    }

    @Nested
    @DisplayName("Stack Basics")
    public class StackBasics {

        @Test
        @DisplayName("Check starting from an Empty Stack")
        public void Empty() {
            NewEmptyContainer();

            TestTop(null);            // Peek empty
            TestPop(true);            // Pop empty (expect empty/true)
            TestTopNPop(null, true);  // Pop return empty

            TestSize(0, false);
        }

        @Test
        @DisplayName("Check starting from a NonEmpty Stack")
        public void NonEmpty() {
            // Initial State: [2, 1, 3, 0, 4] (Top is 2)
            NewNonEmptyContainer();

            TestSize(5, false);

            // 1. Pop '2'
            // State: [1, 3, 0, 4]
            TestTopNPop(2L, false);

            // 2. Peek (Should be '1')
            TestTop(1L);

            // 3. Push '5', then '6'
            // State: [5, 1, 3, 0, 4]
            TestPush(5L);
            // State: [6, 5, 1, 3, 0, 4]
            TestPush(6L);

            // 4. Peek '6'
            TestTop(6L);

            // 5. Pop '6'
            // State: [5, 1, 3, 0, 4]
            TestTopNPop(6L, false);

            // 6. Void Pop '5'
            // State: [1, 3, 0, 4]
            TestPop(false);

            // 7. Verify we are back to '1'
            TestTop(1L);

            TestClear();
            TestTopNPop(null, true);
        }
    }
}
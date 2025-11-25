package zapsdtest.simpletest.apsd.classes.containers.collections.concretecollections.generic;

import org.junit.jupiter.api.*;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.iterators.ForwardIterator;

abstract public class XSortedChainITest extends XSortedChainTest<Long> {

    // --- Helper for debugging ---
    protected void TestPrintContent(String label) {
        System.out.print("   [INFO] " + label + ": [ ");
        if (ThisContainer() != null) {
            ForwardIterator<Long> it = ThisContainer().FIterator();
            while(it.IsValid()) {
                System.out.print(it.GetCurrent() + " ");
                it.Next();
            }
        }
        System.out.println("]");
    }

    @Override
    public void NewNonEmptyContainer() {
        // Setup Phase
        NewEmptyContainer();

        // Insertions (Auto-Sorts)
        // Input:  4, 0, 5, 9, 2, 1, 0, 5, 1
        // Result: 0, 0, 1, 1, 2, 4, 5, 5, 9
        TestInsert(4L, true);
        TestInsert(0L, true);
        TestInsert(5L, true);
        TestInsert(9L, true);
        TestInsert(2L, true);
        TestInsert(1L, true);
        TestInsert(0L, true); // Duplicates allowed in Chain
        TestInsert(5L, true);
        TestInsert(1L, true);

        TestSize(9, false);
        TestPrintContent("Initial Sorted Chain");
    }

    @Nested
    @DisplayName("SortedChain Basics")
    public class SortedChainBasics {

        @Test
        @DisplayName("Check starting from an Empty SortedChain")
        public void Empty() {
            NewEmptyContainer();

            // Access on Empty
            TestGetFirst(0L, true); // Expect Exception
            TestGetLast(0L, true);  // Expect Exception
            TestGetAt(Natural.Of(1), 0L, true); // Expect Exception

            TestExists(0L, false);
            TestPrintContent("Empty State");

            TestFoldBackward((dat, acc) -> acc + dat, 0L, 0L);

            // Removal on Empty
            TestRemove(0L, false);
            TestRemoveFirst(); // Should trigger exception check in interface
            TestRemoveLast();  // Should trigger exception check in interface
        }

        @Test
        @DisplayName("Check starting from a NonEmpty SortedChain")
        public void NonEmpty() {
            // State: [0, 0, 1, 1, 2, 4, 5, 5, 9] (Sum: 27)
            NewNonEmptyContainer();

            // 1. Access
            TestGetFirst(0L, false);
            TestGetLast(9L, false);

            // Index 4 is the 5th element -> '2'
            TestGetAt(Natural.Of(4), 2L, false);

            TestExists(4L, true);
            TestPrintContent("State 1");

            // 2. Folds (Sum = 27)
            TestFoldForward((dat, acc) -> acc + dat, 0L, 27L);
            TestFoldBackward((dat, acc) -> acc + dat, 0L, 27L);

            // 3. Remove First (Removes a '0')
            // State: [0, 1, 1, 2, 4, 5, 5, 9] (Sum: 27, wait... 0 does not change sum)
            TestRemoveFirst();
            TestFoldForward((dat, acc) -> acc + dat, 0L, 27L);

            // 4. Remove Last (Removes '9')
            // State: [0, 1, 1, 2, 4, 5, 5] (Sum: 18)
            TestRemoveLast();
            TestFoldForward((dat, acc) -> acc + dat, 0L, 18L);

            // 5. Remove At Index 5 (6th element) -> Value '5'
            // State: [0, 1, 1, 2, 4, 5] (Sum: 13)
            TestAtNRemove(Natural.Of(5), 5L, false);
            TestFoldBackward((dat, acc) -> acc + dat, 0L, 13L);

            TestSize(6, false);

            // 6. Insert '3' (Auto-sorts into middle)
            // State: [0, 1, 1, 2, 3, 4, 5] (Sum: 16)
            TestInsert(3L, true);
            TestPrintContent("State 2");

            // 7. Successor of '6' (Largest is 5, so Successor is null/none)
            // Assuming TestSuccessor handles null expectation for "Not Found"
            TestSuccessor(6L, null);

            TestFoldBackward((dat, acc) -> acc + dat, 0L, 16L);

            TestClear();
            TestSize(0, false);
        }
    }
}
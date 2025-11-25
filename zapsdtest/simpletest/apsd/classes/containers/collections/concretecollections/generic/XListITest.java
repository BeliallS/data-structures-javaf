package zapsdtest.simpletest.apsd.classes.containers.collections.concretecollections.generic;

import org.junit.jupiter.api.*;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.iterators.ForwardIterator;

abstract public class XListITest extends XListTest<Long> {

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
        // Setup state: [1, 2, 5, 0, 4, 9, 0, 5, 1]
        NewEmptyContainer();
        TestInsert(0L, true);       // [0]
        TestInsertLast(4L);         // [0, 4]
        TestInsertFirst(5L);        // [5, 0, 4]
        TestInsertLast(9L);         // [5, 0, 4, 9]
        TestInsertFirst(2L);        // [2, 5, 0, 4, 9]
        TestInsertFirst(1L);        // [1, 2, 5, 0, 4, 9]
        TestInsert(0L, true);       // [1, 2, 5, 0, 4, 9, 0]
        TestInsert(5L, true);       // [1, 2, 5, 0, 4, 9, 0, 5]
        TestInsertLast(1L);         // [1, 2, 5, 0, 4, 9, 0, 5, 1]

        TestSize(9, false);
        TestPrintContent("Initial List");
    }

    @Nested
    @DisplayName("List Basics")
    public class ListBasics {

        @Test
        @DisplayName("Check starting from an Empty List")
        public void Empty() {
            NewEmptyContainer();

            // Access on Empty
            TestGetFirst(0L, true); // Expect Exception
            TestGetLast(0L, true);  // Expect Exception
            TestSetFirst(0L, true); // Expect Exception
            TestSetLast(0L, true);  // Expect Exception
            TestGetAt(Natural.Of(1), 0L, true);
            TestSetAt(0L, Natural.Of(2), true);

            TestExists(0L, false);
            TestPrintContent("Empty State");

            // Fold on Empty
            TestFoldBackward((dat, acc) -> acc + dat, 0L, 0L);

            // Remove on Empty
            TestRemove(0L, false);
            TestRemoveFirst(); // Should check for exception internally
            TestRemoveLast();  // Should check for exception internally
        }

        @Test
        @DisplayName("Check starting from a NonEmpty List")
        public void NonEmpty() {
            // State: [1, 2, 5, 0, 4, 9, 0, 5, 1]
            NewNonEmptyContainer();

            // 1. Check Heads/Tails
            TestGetFirst(1L, false);
            TestGetLast(1L, false);

            // 2. Modify Extremes
            TestSetFirst(2L, false); // Head becomes 2
            TestSetLast(6L, false);  // Tail becomes 6
            // State: [2, 2, 5, 0, 4, 9, 0, 5, 6]

            // 3. Random Access
            // Index 4 is '4'. Index 2 is '5'.
            TestGetAt(Natural.Of(4), 4L, false);
            TestSetAt(10L, Natural.Of(3), false); // Index 3 (0) becomes 10
            // State: [2, 2, 5, 10, 4, 9, 0, 5, 6]

            TestExists(4L, true);
            TestPrintContent("Modified State");

            // 4. Removals
            TestRemoveFirst(); // Removes 2. State: [2, 5, 10, 4, 9, 0, 5, 6]
            TestRemoveLast();  // Removes 6. State: [2, 5, 10, 4, 9, 0, 5]

            // 5. Remove by Index
            // Remove Index 5 (Value 0)
            TestAtNRemove(Natural.Of(5), 0L, false);
            // State: [2, 5, 10, 4, 9, 5]

            TestSize(6, false);

            // 6. Insert At
            // Insert '99' at Index 2
            TestInsertAt(99L, Natural.Of(2), false);
            // State: [2, 5, 99, 10, 4, 9, 5]

            TestGetAt(Natural.Of(2), 99L, false);
            TestSize(7, false);

            TestClear();
            TestSize(0, false);
        }
    }
}
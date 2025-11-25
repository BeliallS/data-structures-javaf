package zapsdtest.simpletest.apsd.classes.containers.sequences.generic;

import org.junit.jupiter.api.*;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.iterators.ForwardIterator;

abstract public class XDynVectorITest extends XDynVectorTest<Long> {

    // --- Helper: Debug Printer ---
    protected void TestPrintContent(String label) {
        System.out.print("   [INFO] " + label + ": [ ");
        if (ThisContainer() != null) {
            ForwardIterator<Long> it = ThisContainer().FIterator();
            while(it.IsValid()) {
                Object val = it.GetCurrent();
                System.out.print((val == null ? "_" : val) + " ");
                it.Next();
            }
        }
        System.out.println("] Size: " + (ThisContainer() == null ? "0" : ThisContainer().Size()));
    }

    @Override
    public void NewNonEmptyContainer() {
        NewEmptyContainer();

        // 1. Setup Phase
        TestSetFirst(0L, true); // Fail on empty

        // 2. Expand to 1 -> [null]
        TestExpandWithNumber(Natural.Of(1));
        TestSetFirst(0L, false); // -> [0]

        // 3. Expand to 5 -> [0, null, null, null, null]
        TestExpandWithNumber(Natural.Of(4));
        TestSize(5, false);

        // 4. Swap (0 and 3) -> [null, null, null, 0, null]
        TestSwap(Natural.ZERO, Natural.Of(3), false);

        // 5. Populate
        TestSetFirst(4L, false);             // [4, null, null, 0, null]
        TestSetAt(3L, Natural.Of(1), false); // [4, 3, null, 0, null]
        TestSetAt(2L, Natural.Of(2), false); // [4, 3, 2, 0, null]
        TestSetAt(1L, Natural.Of(5), true);  // OOB check (Index 5 on Size 5)
        TestSetLast(1L, false);              // [4, 3, 2, 0, 1]

        TestSize(5, false);
        TestPrintContent("Initial Dynamic Vector");
    }

    @Nested
    @DisplayName("DynVector Basics")
    public class VectorBasics {

        @Test
        @DisplayName("Check starting from an Empty Vector")
        public void Empty() {
            NewEmptyContainer();

            // Access Checks
            TestGetFirst(0L, true);
            TestGetLast(0L, true);
            TestSetFirst(0L, true);
            TestSetLast(0L, true);
            TestGetAt(Natural.Of(1), 0L, true);
            TestSetAt(0L, Natural.Of(2), true);

            TestExists(4L, false);
            TestPrintContent("Empty State");

            TestFoldBackward((dat, acc) -> acc + dat, 0L, 0L);
        }

        @Test
        @DisplayName("Check starting from a NonEmpty Vector")
        public void NonEmpty() {
            // Initial State: [4, 3, 2, 0, 1]
            NewNonEmptyContainer();

            // 1. Basic Access
            TestGetFirst(4L, false);
            TestGetLast(1L, false);

            // 2. Modify
            TestSetFirst(5L, false); // [5, 3, 2, 0, 1]
            TestSetLast(4L, false);  // [5, 3, 2, 0, 4]

            TestExists(4L, true);

            // 3. Folds
            // Sum: 5+3+2+0+4 = 14
            TestFoldForward((dat, acc) -> acc + dat, 0L, 14L);
            // Product: 5*3*2*0*4 = 0
            TestFoldForward((dat, acc) -> acc * dat, 1L, 0L);

            // 4. Update
            TestGetAt(Natural.Of(3), 0L, false);
            TestSetAt(1L, Natural.Of(3), false); // [5, 3, 2, 1, 4]

            // Product: 5*3*2*1*4 = 120
            TestFoldForward((dat, acc) -> acc * dat, 1L, 120L);

            TestPrintContent("Before Shrink");

            // 5. Realloc (Shrink) -> [5, 3]
            TestRealloc(Natural.Of(2));
            TestPrintContent("After Shrink");

            TestFoldForward((dat, acc) -> acc * dat, 1L, 15L);

            // 6. Realloc (Grow) -> [5, 3, null, null]
            TestRealloc(Natural.Of(4));

            // 7. Shift Right (Dynamic = Expand)
            // Shift Index 1 ('3') by 2.
            // State: [5, null, null, 3, null, null] (Size becomes 6)
            TestShiftRight(Natural.ONE, Natural.Of(2));
            TestPrintContent("After Shift Right");

            // FIX: Size check adjusted for Dynamic Vector (4 + 2 = 6)
            TestSize(6L, false);

            // 8. Shift Left (Dynamic = Reduce)
            // Shift Index 0 ('5') by 1. (Removes Index 0)
            // State: [null, null, 3, null, null] (Size becomes 5)
            TestShiftLeft(Natural.ZERO, Natural.ONE);

            // FIX: Size check adjusted (6 - 1 = 5)
            TestSize(5L, false);

            // 9. Shift Right Again
            // Insert 2 gaps at 0.
            // State: [null, null, null, null, 3, null, null] (Size 7)
            TestShiftRight(Natural.ZERO, Natural.Of(2));
            TestPrintContent("Before First/Last Shift");

            // 10. First/Last Shift
            TestShiftFirstRight(); // Insert gap at head -> Size 8
            TestShiftLastRight();  // Append gap at tail -> Size 9

            // FIX: Final size check
            TestSize(9L, false);
            TestPrintContent("Final State");

            TestClear();
            TestSize(0L, false);
        }
    }
}
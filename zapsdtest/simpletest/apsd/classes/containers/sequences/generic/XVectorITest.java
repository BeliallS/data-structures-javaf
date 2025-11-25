package zapsdtest.simpletest.apsd.classes.containers.sequences.generic;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.iterators.ForwardIterator;
import org.junit.jupiter.api.*;

abstract public class XVectorITest extends XVectorTest<Long> {

    // --- Helper: Debug Printer ---
    protected void TestPrintContent(String label) {
        System.out.print("   [INFO] " + label + ": [ ");
        if (ThisContainer() != null) {
            // Assuming Vector is Iterable
            ForwardIterator<Long> it = ThisContainer().FIterator();
            while(it.IsValid()) {
                Object val = it.GetCurrent();
                System.out.print((val == null ? "_" : val) + " ");
                it.Next();
            }
        }
        System.out.println("]");
    }

    @Override
    public void NewNonEmptyContainer() {
        // Setup Phase
        NewEmptyContainer();

        // 1. Initial Init
        TestSetFirst(0L, true); // Should fail (Empty)

        // 2. Realloc to 1
        TestRealloc(Natural.Of(1)); // Size: 1 [null]
        TestSetFirst(0L, false);    // [0]

        // 3. Realloc to 5
        TestRealloc(Natural.Of(5)); // Size: 5 [0, null, null, null, null]
        TestSize(5, false);

        // 4. Swap Logic (Swap index 0 and 3) -> [null, null, null, 0, null]
        // Wait, typical Realloc usually keeps data at 0.
        // Assuming Swap(0, 3) makes [null, null, null, 0, null]
        // (Actual values depend on Realloc implementation, usually preserves order)
        TestSwap(Natural.ZERO, Natural.Of(3), false);

        // 5. Populate
        TestSetFirst(4L, false);             // [4, ..., 0, null]
        TestSetAt(3L, Natural.Of(1), false); // [4, 3, ..., 0, null]
        TestSetAt(2L, Natural.Of(2), false); // [4, 3, 2, 0, null]

        // 6. Out of Bounds Check
        TestSetAt(1L, Natural.Of(5), true);  // Index 5 is OOB for Size 5

        TestSetLast(1L, false);              // [4, 3, 2, 0, 1]

        TestSize(5, false);
        TestPrintContent("Initial Static Vector");
    }

    @Nested
    @DisplayName("Vector Basics")
    public class VectorBasics {

        @Test
        @DisplayName("Check starting from an Empty Vector")
        public void Empty() {
            NewEmptyContainer();

            // Access on Empty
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

            // 2. Modification
            TestSetFirst(5L, false); // [5, 3, 2, 0, 1]
            TestSetLast(4L, false);  // [5, 3, 2, 0, 4]

            TestExists(4L, true);

            // 3. Fold (Sum)
            // 5+3+2+0+4 = 14
            TestFoldForward((dat, acc) -> acc + dat, 0L, 14L);

            // 4. Fold (Product)
            // 5*3*2*0*4 = 0
            TestFoldForward((dat, acc) -> acc * dat, 1L, 0L);

            // 5. Update Index 3 (was 0)
            TestGetAt(Natural.Of(3), 0L, false);
            TestSetAt(1L, Natural.Of(3), false); // [5, 3, 2, 1, 4]

            // 6. Fold Product Again
            // 5*3*2*1*4 = 120
            TestFoldForward((dat, acc) -> acc * dat, 1L, 120L);

            TestPrintContent("Before Shrink");

            // 7. Realloc (Shrink)
            // [5, 3] (Truncates end)
            TestRealloc(Natural.Of(2));
            TestPrintContent("After Shrink");

            // 5*3 = 15
            TestFoldForward((dat, acc) -> acc * dat, 1L, 15L);

            // 8. Realloc (Grow)
            // [5, 3, null, null]
            TestRealloc(Natural.Of(4));

            // 9. Shift Right (Static)
            // Shift Index 1 ('3') right by 2 spots -> To Index 3.
            // Index 1 becomes null (Gap).
            // State: [5, null, null, 3]
            TestShiftRight(Natural.ONE, Natural.Of(2));
            TestPrintContent("After Shift Right");

            // 10. Shift Left (Static)
            // Shift Index 0 ('5') Left by 1.
            // This is effectively a "Remove First".
            // Index 0 becomes the old Index 1 (null).
            // State: [null, null, 3, null]
            TestShiftLeft(Natural.ZERO, Natural.ONE);
            TestPrintContent("After Shift Left");

            // 11. Size Check
            // Static Vector: Size implies Capacity, so it stays 4.
            TestSize(4L, false);

            // 12. Shift Right on Nulls
            TestShiftRight(Natural.ZERO, Natural.Of(2));

            TestSize(4L, false);
            TestPrintContent("Final State");

            TestClear(); // Should likely just null everything or Realloc(0)
            TestSize(0L, false);
        }
    }
}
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
            // Initial State: [4, 3, 2, 0, 1], Size=5
            NewNonEmptyContainer();

            // 1. Basic Access
            TestGetFirst(4L, false);
            TestGetLast(1L, false);

            // 2. Modify
            TestSetFirst(5L, false); // -> [5, 3, 2, 0, 1]
            TestSetLast(4L, false);  // -> [5, 3, 2, 0, 4]
            TestExists(4L, true);

            // 3. Folds
            TestFoldForward((dat, acc) -> acc + dat, 0L, 14L); // Sum
            TestFoldForward((dat, acc) -> acc * dat, 1L, 0L);  // Product

            // 4. Update
            TestGetAt(Natural.Of(3), 0L, false);
            TestSetAt(1L, Natural.Of(3), false); // -> [5, 3, 2, 1, 4]
            TestFoldForward((dat, acc) -> acc * dat, 1L, 120L); // Product again
            TestPrintContent("Before Shrink");

            // 5. Realloc (Shrink)
            // NOTA: Realloc in DynVector cambia la CAPACITÀ. La dimensione (elementi validi)
            // viene troncata se la nuova capacità è inferiore alla dimensione corrente.
            // State: [5, 3, 2, 1, 4] (Size 5) -> Realloc(2) -> State: [5, 3] (Size 2, Cap 2)
            TestRealloc(Natural.Of(2));
            TestPrintContent("After Shrink");
            TestSize(2, false); // Dimensione troncata a 2
            TestFoldForward((dat, acc) -> acc * dat, 1L, 15L);

            // 6. Realloc (Grow)
            // La dimensione (2) NON cambia, solo la capacità.
            // State: [5, 3] (Size 2, Cap 2) -> Realloc(4) -> State: [5, 3] (Size 2, Cap 4)
            TestRealloc(Natural.Of(4));
            TestSize(2, false); // Dimensione resta 2

            // 7. Shift Right (Dynamic = Expand)
            // Stato: [5, 3] (Size 2, Cap 4). ShiftRight(pos=1, num=2)
            // La dimensione diventa 2 + 2 = 4.
            // Stato: [5, null, null, 3]
            TestShiftRight(Natural.ONE, Natural.Of(2));
            TestPrintContent("After Shift Right");
            TestSize(4L, false); // CORREZIONE: La dimensione è 4 (2 + 2)

            // 8. Shift Left (Dynamic = Reduce)
            // Stato: [5, null, null, 3] (Size 4). ShiftLeft(pos=0, num=1)
            // Rimuove l'elemento in testa. La dimensione diventa 4 - 1 = 3.
            // Stato: [null, null, 3, null]
            TestShiftLeft(Natural.ZERO, Natural.ONE);
            TestSize(3L, false); // CORREzione: La dimensione è 3 (4 - 1)

            // 9. Shift Right Again
            // Stato: [null, null, 3, null] (Size 3). ShiftRight(pos=0, num=2)
            // Inserisce 2 spazi all'inizio. La dimensione diventa 3 + 2 = 5.
            // Stato: [null, null, null, null, 3]
            TestShiftRight(Natural.ZERO, Natural.Of(2));
            TestPrintContent("Before First/Last Shift");
            TestSize(5L, false); // CORREZIONE: La dimensione è 5 (3 + 2)

            // 10. First/Last Shift
            // Stato: [null, null, null, null, 3] (Size 5)
            TestShiftFirstRight(); // Inserisce spazio in testa -> Size 6
            TestShiftLastRight();  // Inserisce spazio in coda -> Size 7

            // CORREZIONE: La dimensione finale è 7
            TestSize(7L, false);
            TestPrintContent("Final State");

            TestClear();
            TestSize(0L, false);
        }
    }
}

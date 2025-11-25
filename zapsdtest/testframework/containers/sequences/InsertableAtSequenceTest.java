package zapsdtest.testframework.containers.sequences;

import apsd.interfaces.containers.sequences.InsertableAtSequence;
import apsd.classes.utilities.Natural;

import static org.junit.jupiter.api.Assertions.*;

public interface InsertableAtSequenceTest<Data, Con extends InsertableAtSequence<Data>> extends SequenceTest<Data, Con> {

    default void TestInsertAt(Data element, Natural position, boolean expectException) {
        BeginTest("InsertAt");
        long initialSize = ThisContainer().Size().ToLong();

        if (expectException) {
            assertThrows(IndexOutOfBoundsException.class,
                    () -> ThisContainer().InsertAt(element, position),
                    "InsertAt should throw exception for invalid position: " + position);
        } else {
            // 1. Snapshot the element currently at that position (if any)
            Data elementPreviouslyAtPos = null;
            boolean hasElementAtPos = ThisContainer().IsInBound(position);
            if (hasElementAtPos) {
                elementPreviouslyAtPos = ThisContainer().GetAt(position);
            }

            // 2. Action
            ThisContainer().InsertAt(element, position);

            // 3. Size Check
            assertEquals(initialSize + 1, ThisContainer().Size().ToLong(),
                    "Size should increase by 1 after InsertAt");

            // 4. Content Check (New Element)
            assertEquals(element, ThisContainer().GetAt(position),
                    "InsertAt should place element at correct position");

            // 5. Shift Verification (Old Element)
            // If there was something there, it should now be at position + 1
            if (hasElementAtPos) {
                Natural nextPos = position.Increment();
                assertEquals(elementPreviouslyAtPos, ThisContainer().GetAt(nextPos),
                        "Existing elements should shift to the right after insertion");
            }
        }
        EndTest();
    }

    default void TestInsertFirst(Data element) {
        BeginTest("InsertFirst");
        long initialSize = ThisContainer().Size().ToLong();

        // Snapshot old head
        Data oldHead = null;
        if (!ThisContainer().IsEmpty()) {
            oldHead = ThisContainer().GetFirst();
        }

        ThisContainer().InsertFirst(element);

        assertEquals(initialSize + 1, ThisContainer().Size().ToLong(),
                "Size should increase by 1 after InsertFirst");
        assertEquals(element, ThisContainer().GetFirst(),
                "InsertFirst should place element at beginning");

        // Verify Shift
        if (oldHead != null) {
            assertEquals(oldHead, ThisContainer().GetAt(Natural.Of(1)),
                    "Old Head should act as the second element (Index 1) now");
        }
        EndTest();
    }

    default void TestInsertLast(Data element) {
        BeginTest("InsertLast");
        long initialSize = ThisContainer().Size().ToLong();

        // Snapshot old tail checks (optional, ensures we didn't overwrite it)
        Data oldTail = null;
        if (!ThisContainer().IsEmpty()) {
            oldTail = ThisContainer().GetLast();
        }

        ThisContainer().InsertLast(element);

        assertEquals(initialSize + 1, ThisContainer().Size().ToLong(),
                "Size should increase by 1 after InsertLast");
        assertEquals(element, ThisContainer().GetLast(),
                "InsertLast should place element at end");

        // Verify Integrity
        if (oldTail != null) {
            // The old tail should still be at (Size - 2)
            long oldTailIndex = ThisContainer().Size().ToLong() - 2;
            assertEquals(oldTail, ThisContainer().GetAt(Natural.Of(oldTailIndex)),
                    "Old Tail should remain adjacent to the new Tail");
        }
        EndTest();
    }

}
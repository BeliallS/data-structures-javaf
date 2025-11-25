package zapsdtest.testframework.containers.sequences;

import apsd.interfaces.containers.sequences.Vector;
import apsd.classes.utilities.Natural;
import zapsdtest.testframework.containers.base.ReallocableContainerTest;

import static org.junit.jupiter.api.Assertions.*;

public interface VectorTest<Data, Con extends Vector<Data>> extends MutableSequenceTest<Data, Con>, ReallocableContainerTest<Con> {

    // --- Left Shifts (Data moves to lower indices, Overwriting target) ---

    default void TestShiftLeft(Natural position, Natural number) {
        BeginTest("ShiftLeft (Block)");
        long initialSize = ThisContainer().Size().ToLong();
        long shiftAmount = number.ToLong();
        long targetPos = position.ToLong();

        // 1. Snapshot Data: The element at (position + number) should end up at (position)
        Data expectedNewOccupant = null;
        boolean hasSourceData = (targetPos + shiftAmount < initialSize);

        if (hasSourceData) {
            expectedNewOccupant = ThisContainer().GetAt(Natural.Of(targetPos + shiftAmount));
        }

        // 2. Action
        ThisContainer().ShiftLeft(position, number);

        // 3. Size Invariant
        assertEquals(initialSize, ThisContainer().Size().ToLong(),
                "Size should be preserved after ShiftLeft (Memory operation)");

        // 4. Data Movement Verification
        if (hasSourceData) {
            assertEquals(expectedNewOccupant, ThisContainer().GetAt(position),
                    "Data from right should have shifted left into position " + position);
        }

        // 5. Vacated Space Verification (The end of the vector usually becomes null)
        // Assuming standard vector behavior: items at the very end are nulled out
        Data lastItem = ThisContainer().GetAt(Natural.Of(initialSize - 1));
        assertNull(lastItem, "ShiftLeft should leave nulls at the end of the container");

        EndTest();
    }

    default void TestShiftLeft(Natural position) {
        BeginTest("ShiftLeft (Single)");
        // Reuse logic or implement single-step check
        TestShiftLeft(position, Natural.ONE);
        EndTest();
    }

    default void TestShiftFirstLeft() {
        BeginTest("ShiftFirstLeft");
        // Essentially ShiftLeft(0, 1)

        long initialSize = ThisContainer().Size().ToLong();
        Data secondElement = null;
        if (initialSize > 1) {
            secondElement = ThisContainer().GetAt(Natural.Of(1));
        }

        ThisContainer().ShiftFirstLeft();

        assertEquals(initialSize, ThisContainer().Size().ToLong(), "Size should be preserved");

        if (secondElement != null) {
            assertEquals(secondElement, ThisContainer().GetFirst(),
                    "The second element should have shifted into the first position");
        }
        EndTest();
    }

    default void TestShiftLastLeft() {
        BeginTest("ShiftLastLeft");
        // This is effectively a no-op on the structure of data,
        // but usually clears the last element (or shifts it off the cliff).
        long initialSize = ThisContainer().Size().ToLong();
        ThisContainer().ShiftLastLeft();
        assertEquals(initialSize, ThisContainer().Size().ToLong(), "Size should be preserved");

        if (initialSize > 0) {
            assertNull(ThisContainer().GetLast(), "ShiftLastLeft should nullify the last element");
        }
        EndTest();
    }

    // --- Right Shifts (Data moves to higher indices, Creating gaps) ---

    default void TestShiftRight(Natural position, Natural number) {
        BeginTest("ShiftRight (Block)");
        long initialSize = ThisContainer().Size().ToLong();
        long shiftAmount = number.ToLong();
        long startPos = position.ToLong();

        // 1. Snapshot: The element at 'position' should move to 'position + number'
        Data dataToMove = null;
        boolean canMove = (startPos + shiftAmount < initialSize); // Can only check if it doesn't fall off edge

        if (ThisContainer().IsInBound(position)) {
            dataToMove = ThisContainer().GetAt(position);
        }

        // 2. Action
        ThisContainer().ShiftRight(position, number);

        assertEquals(initialSize, ThisContainer().Size().ToLong(),
                "Size should be preserved after ShiftRight");

        // 3. Gap Verification
        for(long i = 0; i < shiftAmount; i++) {
            // CORREZIONE: Convertiamo in long, sommiamo, e riconvertiamo in Natural
            long calculatedIndex = position.ToLong() + i;

            // Use safe bounds check in case position is near end
            if (calculatedIndex < initialSize) {
                Natural gapIndex = Natural.Of(calculatedIndex);
                assertNull(ThisContainer().GetAt(gapIndex),
                        "Position " + gapIndex + " should be null (Gap)");
            }
        }

        // 4. Data Movement Verification
        if (canMove && dataToMove != null) {
            // CORREZIONE: Stessa logica qui per calcolare la destinazione
            long calculatedDestIndex = position.ToLong() + number.ToLong();
            Natural destIndex = Natural.Of(calculatedDestIndex);

            assertEquals(dataToMove, ThisContainer().GetAt(destIndex),
                    "Data should have shifted right to index " + destIndex);
        }
        EndTest();
    }

    default void TestShiftRight(Natural position) {
        BeginTest("ShiftRight (Single)");
        TestShiftRight(position, Natural.ONE);
        EndTest();
    }

    default void TestShiftFirstRight() {
        BeginTest("ShiftFirstRight");
        long initialSize = ThisContainer().Size().ToLong();

        // Snapshot Head
        Data oldHead = null;
        if (!ThisContainer().IsEmpty()) oldHead = ThisContainer().GetFirst();

        ThisContainer().ShiftFirstRight();

        assertEquals(initialSize, ThisContainer().Size().ToLong(), "Size should be preserved");
        assertNull(ThisContainer().GetFirst(), "First position should be null");

        // Verify old head moved to index 1
        if (oldHead != null && initialSize > 1) {
            assertEquals(oldHead, ThisContainer().GetAt(Natural.Of(1)),
                    "Old Head should act as second element now");
        }
        EndTest();
    }

    default void TestShiftLastRight() {
        BeginTest("ShiftLastRight");
        long initialSize = ThisContainer().Size().ToLong();
        ThisContainer().ShiftLastRight();
        assertEquals(initialSize, ThisContainer().Size().ToLong(), "Size should be preserved");
        assertNull(ThisContainer().GetLast(), "Last position should be null");
        EndTest();
    }

}
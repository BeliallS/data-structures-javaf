package zapsdtest.testframework.containers.sequences;

import apsd.interfaces.containers.sequences.DynVector;
import apsd.classes.utilities.Natural;
import zapsdtest.testframework.containers.base.ResizableContainerTest;

import static org.junit.jupiter.api.Assertions.*;

public interface DynVectorTest<Data, Con extends DynVector<Data>> extends VectorTest<Data, Con>, ResizableContainerTest<Con> {

    // --- Insertion / Removal Wrappers ---

    default void TestInsertAtWithAutoExpansion(Natural position, Data element) {
        BeginTest("InsertAtWithAutoExpansion");
        long initialSize = ThisContainer().Size().ToLong();

        ThisContainer().InsertAt(element, position);

        assertEquals(initialSize + 1, ThisContainer().Size().ToLong(),
                "InsertAt should automatically expand size");
        assertEquals(element, ThisContainer().GetAt(position),
                "Element should be present at insertion point");
        EndTest();
    }

    default void TestAtNRemoveWithAutoReduction(Natural position, Data expectedElement) {
        BeginTest("AtNRemoveWithAutoReduction");
        long initialSize = ThisContainer().Size().ToLong();

        Data removed = ThisContainer().AtNRemove(position);

        assertEquals(expectedElement, removed, "AtNRemove should return the removed element");
        assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                "AtNRemove should automatically reduce size");
        EndTest();
    }

    // --- CRITICAL OVERRIDES: Shift Left (Shrink) ---

    @Override
    default void TestShiftLeft(Natural position, Natural number) {
        BeginTest("ShiftLeft (Dynamic)");
        long initialSize = ThisContainer().Size().ToLong();
        long shiftAmount = number.ToLong();
        long targetPos = position.ToLong();

        // Snapshot data that should move
        Data expectedNewOccupant = null;
        if (targetPos + shiftAmount < initialSize) {
            expectedNewOccupant = ThisContainer().GetAt(Natural.Of(targetPos + shiftAmount));
        }

        ThisContainer().ShiftLeft(position, number);

        // Dynamic Vectors MUST shrink
        assertEquals(initialSize - shiftAmount, ThisContainer().Size().ToLong(),
                "ShiftLeft should automatically Reduce size (Dynamic Vector)");

        if (expectedNewOccupant != null) {
            assertEquals(expectedNewOccupant, ThisContainer().GetAt(position),
                    "Data should have shifted left");
        }
        EndTest();
    }

    @Override
    default void TestShiftLeft(Natural position) {
        TestShiftLeft(position, Natural.ONE);
    }

    @Override
    default void TestShiftFirstLeft() {
        BeginTest("ShiftFirstLeft (Dynamic)");
        long initialSize = ThisContainer().Size().ToLong();

        ThisContainer().ShiftFirstLeft();

        assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                "ShiftFirstLeft should reduce size by 1");
        EndTest();
    }

    @Override
    default void TestShiftLastLeft() {
        BeginTest("ShiftLastLeft (Dynamic)");
        long initialSize = ThisContainer().Size().ToLong();

        ThisContainer().ShiftLastLeft();

        assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                "ShiftLastLeft should reduce size by 1");
        EndTest();
    }

    // --- CRITICAL OVERRIDES: Shift Right (Expand) ---

    @Override
    default void TestShiftRight(Natural position, Natural number) {
        BeginTest("ShiftRight (Dynamic)");
        long initialSize = ThisContainer().Size().ToLong();
        long shiftAmount = number.ToLong();

        // Snapshot data that should move
        Data dataToMove = null;
        if (ThisContainer().IsInBound(position)) {
            dataToMove = ThisContainer().GetAt(position);
        }

        ThisContainer().ShiftRight(position, number);

        // Dynamic Vectors MUST grow
        assertEquals(initialSize + shiftAmount, ThisContainer().Size().ToLong(),
                "ShiftRight should automatically Expand size (Dynamic Vector)");

        // Gap Verification
        for(long i = 0; i < shiftAmount; i++) {
            long gapIndex = position.ToLong() + i;
            assertNull(ThisContainer().GetAt(Natural.Of(gapIndex)),
                    "Gap index " + gapIndex + " should be null");
        }

        // Data Movement Verification
        if (dataToMove != null) {
            long destIndex = position.ToLong() + shiftAmount;
            assertEquals(dataToMove, ThisContainer().GetAt(Natural.Of(destIndex)),
                    "Data should have shifted right");
        }
        EndTest();
    }

    @Override
    default void TestShiftRight(Natural position) {
        TestShiftRight(position, Natural.ONE);
    }

    @Override
    default void TestShiftFirstRight() {
        BeginTest("ShiftFirstRight (Dynamic)");
        long initialSize = ThisContainer().Size().ToLong();

        ThisContainer().ShiftFirstRight();

        assertEquals(initialSize + 1, ThisContainer().Size().ToLong(),
                "ShiftFirstRight should increase size by 1");
        assertNull(ThisContainer().GetFirst(), "New head should be null");
        EndTest();
    }

    @Override
    default void TestShiftLastRight() {
        BeginTest("ShiftLastRight (Dynamic)");
        long initialSize = ThisContainer().Size().ToLong();

        ThisContainer().ShiftLastRight();

        assertEquals(initialSize + 1, ThisContainer().Size().ToLong(),
                "ShiftLastRight should increase size by 1");
        assertNull(ThisContainer().GetLast(), "New tail should be null");
        EndTest();
    }

}
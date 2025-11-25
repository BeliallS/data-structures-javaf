package zapsdtest.testframework.containers.sequences;

import apsd.interfaces.containers.sequences.RemovableAtSequence;
import apsd.classes.utilities.Natural;

import static org.junit.jupiter.api.Assertions.*;

public interface RemovableAtSequenceTest<Data, Con extends RemovableAtSequence<Data>> extends SequenceTest<Data, Con> {

    default void TestRemoveAt(Natural position, boolean expectException) {
        BeginTest("RemoveAt");

        if (expectException) {
            assertThrows(IndexOutOfBoundsException.class,
                    () -> ThisContainer().RemoveAt(position),
                    "RemoveAt should throw exception for invalid position: " + position);
        } else {
            long initialSize = ThisContainer().Size().ToLong();

            // 1. Snapshot the "Next" element (which should shift into this spot)
            // If we are removing the last element, there is no "next" to check.
            Data expectedNewOccupant = null;
            boolean isLastElement = (position.ToLong() == initialSize - 1);

            if (!isLastElement) {
                expectedNewOccupant = ThisContainer().GetAt(position.Increment());
            }

            // 2. Action
            ThisContainer().RemoveAt(position);

            // 3. Size Check
            assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                    "Size should decrease by 1 after RemoveAt");

            // 4. Shift Verification (Left Shift)
            if (!isLastElement) {
                assertEquals(expectedNewOccupant, ThisContainer().GetAt(position),
                        "Elements to the right should shift left to fill the gap");
            }
        }
        EndTest();
    }

    default void TestAtNRemove(Natural position, Data expectedRemovedElement, boolean expectException) {
        BeginTest("AtNRemove");

        if (expectException) {
            assertThrows(IndexOutOfBoundsException.class,
                    () -> ThisContainer().AtNRemove(position),
                    "AtNRemove should throw exception for invalid position");
        } else {
            long initialSize = ThisContainer().Size().ToLong();

            // 1. Action
            Data removed = ThisContainer().AtNRemove(position);

            // 2. Return Value Check
            assertEquals(expectedRemovedElement, removed,
                    "AtNRemove returned the wrong element");

            // 3. Size Check
            assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                    "Size should decrease by 1 after AtNRemove");
        }
        EndTest();
    }

    default void TestRemoveFirst() {
        BeginTest("RemoveFirst");
        long initialSize = ThisContainer().Size().ToLong();

        if (initialSize == 0) {
            assertThrows(IndexOutOfBoundsException.class,
                    () -> ThisContainer().RemoveFirst(),
                    "RemoveFirst should throw exception on empty sequence");
        } else {
            // Snapshot the SECOND element (which becomes Head)
            Data newHeadExpected = null;
            if (initialSize > 1) {
                newHeadExpected = ThisContainer().GetAt(Natural.Of(1));
            }

            ThisContainer().RemoveFirst();

            assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                    "Size should decrease by 1 after RemoveFirst");

            if (newHeadExpected != null) {
                assertEquals(newHeadExpected, ThisContainer().GetFirst(),
                        "The second element should become the new Head");
            }
        }
        EndTest();
    }

    default void TestFirstNRemove(Data expectedElement) {
        BeginTest("FirstNRemove");
        long initialSize = ThisContainer().Size().ToLong();

        if (initialSize == 0) {
            assertThrows(IndexOutOfBoundsException.class,
                    () -> ThisContainer().FirstNRemove(),
                    "FirstNRemove should throw exception on empty sequence");
        } else {
            Data removed = ThisContainer().FirstNRemove();

            assertEquals(expectedElement, removed,
                    "FirstNRemove should return the first element");
            assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                    "Size should decrease by 1 after FirstNRemove");
        }
        EndTest();
    }

    default void TestRemoveLast() {
        BeginTest("RemoveLast");
        long initialSize = ThisContainer().Size().ToLong();

        if (initialSize == 0) {
            assertThrows(IndexOutOfBoundsException.class,
                    () -> ThisContainer().RemoveLast(),
                    "RemoveLast should throw exception on empty sequence");
        } else {
            // Snapshot the Second-to-Last element (which becomes Tail)
            Data newTailExpected = null;
            if (initialSize > 1) {
                newTailExpected = ThisContainer().GetAt(Natural.Of(initialSize - 2));
            }

            ThisContainer().RemoveLast();

            assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                    "Size should decrease by 1 after RemoveLast");

            if (newTailExpected != null) {
                assertEquals(newTailExpected, ThisContainer().GetLast(),
                        "The second-to-last element should become the new Tail");
            }
        }
        EndTest();
    }

    default void TestLastNRemove(Data expectedElement) {
        BeginTest("LastNRemove");
        long initialSize = ThisContainer().Size().ToLong();

        if (initialSize == 0) {
            assertThrows(IndexOutOfBoundsException.class,
                    () -> ThisContainer().LastNRemove(),
                    "LastNRemove should throw exception on empty sequence");
        } else {
            Data removed = ThisContainer().LastNRemove();
            assertEquals(expectedElement, removed,
                    "LastNRemove should return the last element");
            assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                    "Size should decrease by 1 after LastNRemove");
        }
        EndTest();
    }

}
package zapsdtest.testframework.containers.sequences;

import apsd.interfaces.containers.sequences.MutableSequence;
import apsd.classes.utilities.Natural;
import zapsdtest.testframework.containers.base.MutableIterableContainerTest;

import static org.junit.jupiter.api.Assertions.*;

public interface MutableSequenceTest<Data, Con extends MutableSequence<Data>>
        extends SequenceTest<Data, Con>, MutableIterableContainerTest<Data, Con> {

    default void TestSetAt(Data element, Natural position, boolean expectException) {
        BeginTest("SetAt");
        if (expectException) {
            assertThrows(IndexOutOfBoundsException.class,
                    () -> ThisContainer().SetAt(element, position),
                    "SetAt should throw exception for invalid position");
        } else {
            ThisContainer().SetAt(element, position);
            assertEquals(element, ThisContainer().GetAt(position),
                    "SetAt should modify element at position " + position);
        }
        EndTest();
    }

    default void TestGetNSetAt(Data newElement, Data expectedOld, Natural position, boolean expectException) {
        BeginTest("GetNSetAt");
        if (expectException) {
            assertThrows(IndexOutOfBoundsException.class,
                    // FIX: Was calling SetAt, must call GetNSetAt
                    () -> ThisContainer().GetNSetAt(newElement, position),
                    "GetNSetAt should throw exception for invalid position");
        } else {
            Data oldElement = ThisContainer().GetNSetAt(newElement, position);
            assertEquals(expectedOld, oldElement, "GetNSetAt should return original element");
            assertEquals(newElement, ThisContainer().GetAt(position), "GetNSetAt should set new element");
        }
        EndTest();
    }

    default void TestSetFirst(Data element, boolean expectException) {
        BeginTest("SetFirst");
        if (expectException) {
            assertThrows(IndexOutOfBoundsException.class,
                    () -> ThisContainer().SetFirst(element),
                    "SetFirst should throw exception when sequence is empty");
        } else {
            ThisContainer().SetFirst(element);
            assertEquals(element, ThisContainer().GetFirst(), "SetFirst should modify first element");
        }
        EndTest();
    }

    default void TestGetNSetFirst(Data newElement, Data expectedOld, boolean expectException) {
        BeginTest("GetNSetFirst");
        if (expectException) {
            assertThrows(IndexOutOfBoundsException.class,
                    // FIX: Was calling SetFirst, must call GetNSetFirst
                    () -> ThisContainer().GetNSetFirst(newElement),
                    "GetNSetFirst should throw exception when sequence is empty");
        } else {
            Data oldElement = ThisContainer().GetNSetFirst(newElement);
            assertEquals(expectedOld, oldElement, "GetNSetFirst should return original first element");
            assertEquals(newElement, ThisContainer().GetFirst(), "GetNSetFirst should set new first element");
        }
        EndTest();
    }

    default void TestSetLast(Data element, boolean expectException) {
        BeginTest("SetLast");
        if (expectException) {
            assertThrows(IndexOutOfBoundsException.class,
                    () -> ThisContainer().SetLast(element),
                    "SetLast should throw exception when sequence is empty");
        } else {
            ThisContainer().SetLast(element);
            assertEquals(element, ThisContainer().GetLast(), "SetLast should modify last element");
        }
        EndTest();
    }

    default void TestGetNSetLast(Data newElement, Data expectedOld, boolean expectException) {
        BeginTest("GetNSetLast");
        if (expectException) {
            assertThrows(IndexOutOfBoundsException.class,
                    // FIX: Was calling SetLast, must call GetNSetLast
                    () -> ThisContainer().GetNSetLast(newElement),
                    "GetNSetLast should throw exception when sequence is empty");
        } else {
            Data oldElement = ThisContainer().GetNSetLast(newElement);
            assertEquals(expectedOld, oldElement, "GetNSetLast should return original last element");
            assertEquals(newElement, ThisContainer().GetLast(), "GetNSetLast should set new last element");
        }
        EndTest();
    }

    default void TestSwap(Natural firstPos, Natural secondPos, boolean expectException) {
        BeginTest("Swap");
        if (expectException) {
            assertThrows(IndexOutOfBoundsException.class,
                    () -> {
                        // FIX: Do not test GetAt here. You must test Swap itself!
                        // If Swap has a bug in bounds checking, testing GetAt won't catch it.
                        ThisContainer().Swap(firstPos, secondPos);
                    },
                    "Swap should throw exception for invalid position");
        } else {
            Data firstOriginal = ThisContainer().GetAt(firstPos);
            Data secondOriginal = ThisContainer().GetAt(secondPos);

            ThisContainer().Swap(firstPos, secondPos);

            assertEquals(secondOriginal, ThisContainer().GetAt(firstPos), "Position " + firstPos + " should contain the second element");
            assertEquals(firstOriginal, ThisContainer().GetAt(secondPos), "Position " + secondPos + " should contain the first element");
        }
        EndTest();
    }

}
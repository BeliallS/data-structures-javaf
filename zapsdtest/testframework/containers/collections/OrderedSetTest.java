package zapsdtest.testframework.containers.collections;

import apsd.interfaces.containers.collections.OrderedSet;
import static org.junit.jupiter.api.Assertions.*;

public interface OrderedSetTest<Data extends Comparable<? super Data>, Con extends OrderedSet<Data>> extends SetTest<Data, Con> {

    // --- Retrieval Tests ---

    default void TestMin(Data expectedElement) {
        BeginTest("Min");
        Data min = ThisContainer().Min();
        assertEquals(expectedElement, min, "Min should return " + expectedElement);
        EndTest();
    }

    default void TestMax(Data expectedElement) {
        BeginTest("Max");
        Data max = ThisContainer().Max();
        assertEquals(expectedElement, max, "Max should return " + expectedElement);
        EndTest();
    }

    // --- Removal Tests (Fixed: Added Verification) ---

    default void TestRemoveMin() {
        BeginTest("RemoveMin");
        long initialSize = ThisContainer().Size().ToLong();

        // Optional: Peek at what we are removing to ensure it's gone later
        // Data min = ThisContainer().Min();

        ThisContainer().RemoveMin();

        long newSize = ThisContainer().Size().ToLong();
        assertEquals(initialSize - 1, newSize, "Size should decrease by 1 after RemoveMin");

        // Optional strict check:
        // assertFalse(ThisContainer().Exists(min), "The minimum element should be gone");
        EndTest();
    }

    default void TestRemoveMax() {
        BeginTest("RemoveMax");
        long initialSize = ThisContainer().Size().ToLong();

        ThisContainer().RemoveMax();

        assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                "Size should decrease by 1 after RemoveMax");
        EndTest();
    }

    // --- Retrieve AND Remove Tests ---

    default void TestMinNRemove(Data expectedElement) {
        BeginTest("MinNRemove");
        long initialSize = ThisContainer().Size().ToLong();

        Data min = ThisContainer().MinNRemove();

        assertEquals(expectedElement, min, "MinNRemove should return " + expectedElement);
        assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                "Size should decrease by 1 after MinNRemove");
        EndTest();
    }

    default void TestMaxNRemove(Data expectedElement) {
        BeginTest("MaxNRemove");
        long initialSize = ThisContainer().Size().ToLong();

        Data max = ThisContainer().MaxNRemove();

        assertEquals(expectedElement, max, "MaxNRemove should return " + expectedElement);
        assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                "Size should decrease by 1 after MaxNRemove");
        EndTest();
    }

    // --- Order-Relative Access Tests ---

    default void TestPredecessor(Data element, Data expectedElement) {
        BeginTest("Predecessor");
        Data pred = ThisContainer().Predecessor(element);
        assertEquals(expectedElement, pred, "Predecessor of " + element + " should be " + expectedElement);
        EndTest();
    }

    default void TestSuccessor(Data element, Data expectedElement) {
        BeginTest("Successor");
        Data succ = ThisContainer().Successor(element);
        assertEquals(expectedElement, succ, "Successor of " + element + " should be " + expectedElement);
        EndTest();
    }

    // --- Order-Relative Removal Tests ---

    default void TestRemovePredecessor(Data element, Data expectedRemovedElement) {
        BeginTest("RemovePredecessor");

        // Guard: Ensure the element we expect to remove actually exists first
        // assertTrue(ThisContainer().Exists(expectedRemovedElement), "Setup Error: Expected predecessor must exist before test");

        long initialSize = ThisContainer().Size().ToLong();
        ThisContainer().RemovePredecessor(element);

        assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                "Size should decrease by 1 after RemovePredecessor");

        // FIX: Using the unused parameter to verify the correct item is gone
        assertFalse(ThisContainer().Exists(expectedRemovedElement),
                "The expected predecessor (" + expectedRemovedElement + ") should no longer exist");

        EndTest();
    }

    default void TestRemoveSuccessor(Data element, Data expectedRemovedElement) {
        BeginTest("RemoveSuccessor");
        long initialSize = ThisContainer().Size().ToLong();

        ThisContainer().RemoveSuccessor(element);

        assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                "Size should decrease by 1 after RemoveSuccessor");

        // FIX: Using the unused parameter to verify the correct item is gone
        assertFalse(ThisContainer().Exists(expectedRemovedElement),
                "The expected successor (" + expectedRemovedElement + ") should no longer exist");

        EndTest();
    }

    default void TestPredecessorNRemove(Data element, Data expectedElement) {
        BeginTest("PredecessorNRemove");
        long initialSize = ThisContainer().Size().ToLong();

        Data pred = ThisContainer().PredecessorNRemove(element);

        assertEquals(expectedElement, pred, "Predecessor should return " + expectedElement);
        assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                "Size should decrease by 1");
        EndTest();
    }

    default void TestSuccessorNRemove(Data element, Data expectedElement) {
        BeginTest("SuccessorNRemove");
        long initialSize = ThisContainer().Size().ToLong();

        Data succ = ThisContainer().SuccessorNRemove(element);

        assertEquals(expectedElement, succ, "Successor should return " + expectedElement);
        assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                "Size should decrease by 1");
        EndTest();
    }

}
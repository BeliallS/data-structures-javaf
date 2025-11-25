package zapsdtest.testframework.containers.base;

import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.traits.Predicate;
import apsd.interfaces.traits.Accumulator;

import static org.junit.jupiter.api.Assertions.*;

public interface TraversableContainerTest<Data, Con extends TraversableContainer<Data>> extends MembershipContainerTest<Data, Con> {

    // --- Null Checks (Fail-Safe verification) ---

    default void TestTraverseForwardNullPredicate() {
        BeginTest("TraverseForwardNullPredicate");
        // Assumes library handles null gracefully by doing nothing and returning false
        boolean result = ThisContainer().TraverseForward(null);
        assertFalse(result, "TraverseForward with null predicate should return false");
        EndTest();
    }

    default void TestTraverseBackwardNullPredicate() {
        BeginTest("TraverseBackwardNullPredicate");
        boolean result = ThisContainer().TraverseBackward(null);
        assertFalse(result, "TraverseBackward with null predicate should return false");
        EndTest();
    }

    // --- Traversal Logic ---

    default void TestTraverseForward(Predicate<Data> predicate, boolean expectedResult) {
        BeginTest("TraverseForward");
        boolean result = ThisContainer().TraverseForward(predicate);
        assertEquals(expectedResult, result, "TraverseForward return value mismatch");
        EndTest();
    }

    default void TestTraverseBackward(Predicate<Data> predicate, boolean expectedResult) {
        BeginTest("TraverseBackward");
        boolean result = ThisContainer().TraverseBackward(predicate);
        assertEquals(expectedResult, result, "TraverseBackward return value mismatch");
        EndTest();
    }

    /**
     * REPLACEMENT for TestPrintContent.
     * verifiers the actual order of visitation without cluttering the console.
     * @param expectedString The expected concatenation of elements (e.g., "[ A B C ]")
     */
    default void TestTraverseOrder(String expectedString) {
        BeginTest("TraverseOrder (Verification)");
        StringBuilder sb = new StringBuilder();
        sb.append("[ ");

        // Predicate: Append current data to SB, return false to continue traversing
        boolean interrupted = ThisContainer().TraverseForward(dat -> {
            sb.append(dat);
            sb.append(" ");
            return false; // Continue
        });

        sb.append("]");

        assertFalse(interrupted, "Traversal should complete without interruption");
        assertEquals(expectedString, sb.toString(), "Forward Traversal order is incorrect");
        EndTest();
    }

    // --- Fold (Accumulation) Logic ---

    default void TestFoldForwardNullAccumulator(Data initial) {
        BeginTest("FoldForwardNullAccumulator");
        Data result = ThisContainer().FoldForward(null, initial);
        assertEquals(initial, result, "FoldForward with null accumulator should return initial value");
        EndTest();
    }

    default void TestFoldBackwardNullAccumulator(Data initial) {
        BeginTest("FoldBackwardNullAccumulator");
        Data result = ThisContainer().FoldBackward(null, initial);
        assertEquals(initial, result, "FoldBackward with null accumulator should return initial value");
        EndTest();
    }

    default void TestFoldForward(Accumulator<Data, Data> accumulator, Data initial, Data expected) {
        BeginTest("FoldForward");
        Data result = ThisContainer().FoldForward(accumulator, initial);
        assertEquals(expected, result, "FoldForward calculation incorrect");
        EndTest();
    }

    default void TestFoldBackward(Accumulator<Data, Data> accumulator, Data initial, Data expected) {
        BeginTest("FoldBackward");
        Data result = ThisContainer().FoldBackward(accumulator, initial);
        assertEquals(expected, result, "FoldBackward calculation incorrect");
        EndTest();
    }

    /**
     * New Helper: Specifically checks if Fold respects direction.
     * Useful for non-commutative operations (like String concatenation or Subtraction).
     */
    default void TestFoldDirectionality(Accumulator<Data, Data> accumulator, Data initial,
                                        Data expectedForward, Data expectedBackward) {
        BeginTest("Fold Directionality");

        Data forwardResult = ThisContainer().FoldForward(accumulator, initial);
        assertEquals(expectedForward, forwardResult, "FoldForward failed directionality check");

        Data backwardResult = ThisContainer().FoldBackward(accumulator, initial);
        assertEquals(expectedBackward, backwardResult, "FoldBackward failed directionality check");

        EndTest();
    }
}
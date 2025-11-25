package zapsdtest.testframework.containers.collections;

import apsd.interfaces.containers.collections.SortedChain;
import apsd.classes.utilities.Natural;

import zapsdtest.testframework.containers.sequences.SortedSequenceTest;

import static org.junit.jupiter.api.Assertions.*;

public interface SortedChainTest<Data extends Comparable<? super Data>, Con extends SortedChain<Data>>
        extends OrderedChainTest<Data, Con>, SortedSequenceTest<Data, Con> {

    default void TestSearchPredecessor(Data element, Natural expectedPosition) {
        BeginTest("SearchPredecessor");

        // 1. Perform Search
        Natural position = ThisContainer().SearchPredecessor(element);

        // 2. Structural Checks
        assertNotNull(position, "SearchPredecessor should find a valid position for existing predecessor");
        assertEquals(expectedPosition, position,
                "SearchPredecessor returned the wrong index");

        // 3. Semantic Verification (The Logic Check)
        // The element at 'position' must be strictly smaller than 'element'
        // Note: This assumes the container supports random access (Get) from the Sequence hierarchy
        Data elementAtIndex = ThisContainer().GetAt(position);
        assertTrue(elementAtIndex.compareTo(element) < 0,
                String.format("Logic Error: Element at returned predecessor index (%s) is not smaller than target (%s)",
                        elementAtIndex, element));

        EndTest();
    }

    default void TestSearchSuccessor(Data element, Natural expectedPosition) {
        BeginTest("SearchSuccessor");

        // 1. Perform Search
        Natural position = ThisContainer().SearchSuccessor(element);

        // 2. Structural Checks
        assertNotNull(position, "SearchSuccessor should find a valid position for existing successor");
        assertEquals(expectedPosition, position,
                "SearchSuccessor returned the wrong index");

        // 3. Semantic Verification
        // The element at 'position' must be strictly larger than 'element'
        Data elementAtIndex = ThisContainer().GetAt(position);
        assertTrue(elementAtIndex.compareTo(element) > 0,
                String.format("Logic Error: Element at returned successor index (%s) is not larger than target (%s)",
                        elementAtIndex, element));

        EndTest();
    }

    /**
     * New Test: Verify behavior when no predecessor exists (e.g., searching for the Minimum element).
     * Depending on your API, this might return null, -1, or throw an exception.
     * Assuming strict 'Natural' return implies it might return null for "not found".
     */
    default void TestSearchPredecessorOnMin(Data minElement) {
        BeginTest("SearchPredecessor (Edge Case: Min)");

        // Ensure it is actually the min
        assertEquals(ThisContainer().Min(), minElement, "Setup error: Test element must be the minimum");

        Natural result = ThisContainer().SearchPredecessor(minElement);

        // Adjust assertion based on your API design (Null vs Exception vs Sentinel)
        assertNull(result, "SearchPredecessor on the minimum element should return null (no predecessor exists)");

        EndTest();
    }

}
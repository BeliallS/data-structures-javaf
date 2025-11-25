package zapsdtest.testframework.containers.collections;

import apsd.interfaces.containers.collections.Set;
import apsd.interfaces.containers.iterators.ForwardIterator;

import static org.junit.jupiter.api.Assertions.*;

public interface SetTest<Data, Con extends Set<Data>> extends CollectionTest<Data, Con> {

    default void TestUnion(Set<Data> otherSet) {
        BeginTest("Union");
        long initialSize = ThisContainer().Size().ToLong();
        long otherSize = otherSet.Size().ToLong();

        // Action
        ThisContainer().Union(otherSet);

        // Check 1: Size Invariant
        assertTrue(ThisContainer().Size().ToLong() >= initialSize,
                "Size should not decrease after Union");
        assertTrue(ThisContainer().Size().ToLong() <= initialSize + otherSize,
                "Size cannot exceed the sum of both sets");

        // Check 2: Content Verification (All items from 'otherSet' must now be in 'ThisContainer')
        // We iterate manually to catch the EXACT element that failed
        ForwardIterator<Data> it = otherSet.FIterator();
        while (it.IsValid()) {
            Data item = it.GetCurrent();
            assertTrue(ThisContainer().Exists(item),
                    String.format("Union failed: Element '%s' from the other set is missing in the result", item));
            it.Next();
        }
        EndTest();
    }

    default void TestDifference(Set<Data> otherSet) {
        BeginTest("Difference");
        long initialSize = ThisContainer().Size().ToLong();

        // Action
        ThisContainer().Difference(otherSet);

        // Check 1: Size Invariant
        assertTrue(ThisContainer().Size().ToLong() <= initialSize,
                "Size should not increase after Difference");

        // Check 2: Content Verification (No items from 'otherSet' should remain in 'ThisContainer')
        ForwardIterator<Data> it = otherSet.FIterator();
        while (it.IsValid()) {
            Data item = it.GetCurrent();
            assertFalse(ThisContainer().Exists(item),
                    String.format("Difference failed: Element '%s' should have been removed", item));
            it.Next();
        }
        EndTest();
    }

    default void TestIntersection(Set<Data> otherSet) {
        BeginTest("Intersection");
        long initialSize = ThisContainer().Size().ToLong();

        // Action
        ThisContainer().Intersection(otherSet);

        // Check 1: Size Invariant
        assertTrue(ThisContainer().Size().ToLong() <= initialSize,
                "Size should not increase after Intersection");

        // Check 2: Content Verification
        // (Everything remaining in 'ThisContainer' MUST exist in 'otherSet')
        ForwardIterator<Data> it = ThisContainer().FIterator();

        // GUARD: If the intersection resulted in empty, we print a warning or strictly check
        // if we expected it to be non-empty (hard to know without snapshotting).
        // However, if it IS NOT empty, we must verify the contents.

        while (it.IsValid()) {
            Data item = it.GetCurrent();
            assertTrue(otherSet.Exists(item),
                    String.format("Intersection failed: Element '%s' remained but was not in the other set", item));
            it.Next();
        }
        EndTest();
    }

    /**
     * Special test to ensure Intersection doesn't just clear the list blindly.
     * Requires the caller to provide a set known to have overlaps.
     */
    default void TestIntersectionNonEmpty(Set<Data> overlappingSet) {
        BeginTest("Intersection (Non-Empty Check)");

        // Guard: Check setup
        if (ThisContainer().IsEmpty() || overlappingSet.IsEmpty()) {
            fail("Test Setup Error: Cannot test non-empty intersection with empty sets");
        }

        ThisContainer().Intersection(overlappingSet);

        assertFalse(ThisContainer().IsEmpty(),
                "Intersection of overlapping sets should not result in an empty set");
        EndTest();
    }

}
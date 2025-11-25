package zapsdtest.testframework.containers.base;

import apsd.interfaces.containers.base.ReallocableContainer;
import apsd.interfaces.containers.base.ResizableContainer;
import apsd.classes.utilities.Natural;

import static org.junit.jupiter.api.Assertions.*;

public interface ResizableContainerTest<Con extends ResizableContainer> extends ReallocableContainerTest<Con> {

    default void TestExpand() {
        BeginTest("Expand");
        long initialSize = ThisContainer().Size().ToLong();
        // FIX 1: Retrieve actual Capacity, not Size
        long initialCapacity = ThisContainer().Capacity().ToLong();

        ThisContainer().Expand();

        long newSize = ThisContainer().Size().ToLong();
        long newCapacity = ThisContainer().Capacity().ToLong();

        assertEquals(initialSize + 1, newSize, "Size should increase by 1 after Expand");

        // Logic: Did we have room before?
        if (initialSize < initialCapacity) {
            // If we had room, capacity should usually stay the same (unless your implementation is very aggressive)
            assertEquals(initialCapacity, newCapacity,
                    "Capacity should not change after Expand if sufficient space existed");
        } else {
            // If we were full, we MUST have grown
            assertTrue(newCapacity > initialCapacity,
                    "Capacity must increase after Expand when buffer was full");
        }
        EndTest();
    }

    default void TestExpandWithNumber(Natural number) {
        BeginTest("ExpandWithNumber");
        long initialSize = ThisContainer().Size().ToLong();
        long initialCapacity = ThisContainer().Capacity().ToLong(); // FIX 1

        ThisContainer().Expand(number);

        long newSize = ThisContainer().Size().ToLong();
        long newCapacity = ThisContainer().Capacity().ToLong();
        long added = number.ToLong();

        assertEquals(initialSize + added, newSize,
                "Size should increase by " + number + " after Expand");

        // Logic: Did we have enough room for ALL new items?
        if (initialSize + added <= initialCapacity) {
            assertEquals(initialCapacity, newCapacity,
                    "Capacity should not change after Expand with sufficient space");
        } else {
            assertTrue(newCapacity > initialCapacity,
                    "Capacity must expand to accommodate new elements");
            assertTrue(newCapacity >= initialSize + added,
                    "New capacity must be at least large enough to hold the new total size");
        }
        EndTest();
    }

    default void TestReduce() {
        BeginTest("Reduce");

        // GUARD: Cannot reduce an empty container
        if (ThisContainer().IsEmpty()) {
            fail("TEST SETUP ERROR: Cannot run TestReduce on an empty container.");
        }

        long initialSize = ThisContainer().Size().ToLong();
        long initialCapacity = ThisContainer().Capacity().ToLong(); // FIX 1

        ThisContainer().Reduce();

        long newSize = ThisContainer().Size().ToLong();
        long newCapacity = ThisContainer().Capacity().ToLong();

        assertEquals(initialSize - 1, newSize, "Size should decrease by 1 after Reduce");

        // Logic: Hysteresis (Avoiding 'thrashing' by not shrinking immediately)
        // We calculate if the remaining size is small enough to trigger a shrink.
        // Assuming formula: If (Size < Capacity / ShrinkFactor), then Shrink.
        boolean shouldShrink = (initialSize - 1) * ReallocableContainer.SHRINK_FACTOR < initialCapacity;
        // Note: The specific math depends on your implementation of THRESHOLD_FACTOR.
        // I am generalizing here to check for *reduction* vs *stability*.

        if (!shouldShrink) {
            assertEquals(initialCapacity, newCapacity,
                    "Capacity should not change (hysteresis) until threshold is met");
        } else {
            // If we shrank, capacity should drop, but never below size
            assertTrue(newCapacity <= initialCapacity, "Capacity should decrease or stay same");
            assertTrue(newCapacity >= newSize, "Capacity must never drop below Size");
        }
        EndTest();
    }

    default void TestReduceWithNumber(Natural number) {
        BeginTest("ReduceWithNumber");

        long numToRemove = number.ToLong();
        if (ThisContainer().Size().ToLong() < numToRemove) {
            fail("TEST SETUP ERROR: Container size is smaller than reduction amount.");
        }

        long initialSize = ThisContainer().Size().ToLong();
        long initialCapacity = ThisContainer().Capacity().ToLong(); // FIX 1

        // FIX 2: Call the correct method (Reduce with argument)
        ThisContainer().Reduce(number);

        long newSize = ThisContainer().Size().ToLong();
        long newCapacity = ThisContainer().Capacity().ToLong();

        assertEquals(initialSize - numToRemove, newSize,
                "Size should decrease by " + number + " after Reduce");

        // Simply verify invariants regarding shrinking
        assertTrue(newCapacity <= initialCapacity, "Capacity should never increase during Reduce");
        assertTrue(newCapacity >= newSize, "Capacity must remain >= Size");

        EndTest();
    }
}
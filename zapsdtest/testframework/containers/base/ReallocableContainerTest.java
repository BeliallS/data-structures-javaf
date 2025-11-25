package zapsdtest.testframework.containers.base;

import apsd.interfaces.containers.base.ReallocableContainer;
import apsd.classes.utilities.Natural;

import static org.junit.jupiter.api.Assertions.*;

public interface ReallocableContainerTest<Con extends ReallocableContainer> extends ClearableContainerTest<Con> {

    default void TestCapacity() {
        BeginTest("Capacity");
        long size = ThisContainer().Size().ToLong();
        Natural capacity = ThisContainer().Capacity();

        assertNotNull(capacity, "Capacity() should not return null");

        // The Fundamental Invariant of Dynamic Containers
        assertTrue(capacity.ToLong() >= size,
                String.format("Invariant Fail: Capacity (%d) must be >= Size (%d)", capacity.ToLong(), size));

        EndTest();
    }

    default void TestRealloc(Natural newCapacity) {
        BeginTest("Realloc");

        ThisContainer().Realloc(newCapacity);

        long actualCapacity = ThisContainer().Capacity().ToLong();
        long actualSize = ThisContainer().Size().ToLong();

        // 1. Did we actually get the memory we asked for?
        assertTrue(actualCapacity >= newCapacity.ToLong(),
                "Realloc failed: Capacity should be at least " + newCapacity);

        // 2. Did we accidentally corrupt the invariant?
        assertTrue(actualCapacity >= actualSize,
                "Realloc failed: New capacity is smaller than current data size (Data loss check)");

        EndTest();
    }

    default void TestGrow() {
        BeginTest("Grow");
        long initialCapacity = ThisContainer().Capacity().ToLong();

        ThisContainer().Grow();

        long newCapacity = ThisContainer().Capacity().ToLong();

        // Check 1: Did it actually grow?
        assertTrue(newCapacity > initialCapacity,
                "Grow() should increase the capacity");

        // Check 2: Did it respect the factor? (Optional, depends on strictness of your spec)
        // We use Math.max(1, ...) to ensure 0 * Factor doesn't result in 0 expected growth
        long expectedMin = Math.max(1, (long)(initialCapacity * ReallocableContainer.GROW_FACTOR));
        assertTrue(newCapacity >= expectedMin,
                "Capacity expansion insufficient based on GROW_FACTOR");

        EndTest();
    }

    default void TestGrowWithNumber(Natural number) {
        BeginTest("GrowWithNumber");
        long initialCapacity = ThisContainer().Capacity().ToLong();

        ThisContainer().Grow(number);

        long newCapacity = ThisContainer().Capacity().ToLong();
        long requestedGrowth = initialCapacity + number.ToLong();

        assertTrue(newCapacity >= requestedGrowth,
                "Capacity should cover at least existing + requested amount");

        EndTest();
    }

    default void TestShrink() {
        BeginTest("Shrink");
        long initialCapacity = ThisContainer().Capacity().ToLong();
        long currentSize = ThisContainer().Size().ToLong();

        // GUARD: Use helper to ensure we have excess capacity to shrink
        if (initialCapacity == currentSize) {
            // We cannot shrink if we are already full, unless we force realloc up first
            // Skipping test or forcing a grow here depends on preference.
            // Let's force a grow to make the test valid:
            ThisContainer().Grow();
            initialCapacity = ThisContainer().Capacity().ToLong();
        }

        ThisContainer().Shrink();

        long newCapacity = ThisContainer().Capacity().ToLong();

        // 1. It should have reduced (or stayed same if already at optimum), never increased
        assertTrue(newCapacity <= initialCapacity,
                "Shrink should not increase capacity");

        // 2. CRITICAL: It must never shrink below Size
        assertTrue(newCapacity >= currentSize,
                "Shrink resulted in Data Loss! Capacity < Size");

        EndTest();
    }
}
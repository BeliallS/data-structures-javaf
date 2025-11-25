package zapsdtest.testframework.containers.collections;

import apsd.interfaces.containers.collections.Collection;
import apsd.interfaces.traits.Predicate;
import apsd.interfaces.containers.iterators.ForwardIterator;

import zapsdtest.testframework.containers.base.ClearableContainerTest;
import zapsdtest.testframework.containers.base.InsertableContainerTest;
import zapsdtest.testframework.containers.base.RemovableContainerTest;
import zapsdtest.testframework.containers.base.IterableContainerTest;

import static org.junit.jupiter.api.Assertions.*;

public interface CollectionTest<Data, Con extends Collection<Data>> extends
        ClearableContainerTest<Con>,
        InsertableContainerTest<Data, Con>,
        RemovableContainerTest<Data, Con>,
        IterableContainerTest<Data, Con> {

    /**
     * Tests the Filter operation.
     * @param predicate The condition elements must meet to REMAIN in the collection.
     * (i.e., return true to keep, false to remove).
     */
    default void TestFilter(Predicate<Data> predicate) {
        BeginTest("Filter");

        // 1. Snapshot state
        long initialSize = ThisContainer().Size().ToLong();

        // 2. Perform Action
        ThisContainer().Filter(predicate);

        // 3. Basic Size Invariant
        long newSize = ThisContainer().Size().ToLong();
        assertTrue(newSize <= initialSize,
                "Size should not increase after Filter");

        // 4. Content Verification (Crucial)
        // We must ensure that EVERY element left in the container actually passes the predicate.
        ForwardIterator<Data> it = ThisContainer().FIterator();

        while(it.IsValid()) {
            Data current = it.GetCurrent();
            // Depending on your Predicate interface, this might be .Evaluate(current) or .Test(current)
            // Assuming functional interface style:
            boolean passes = predicate.Apply(current);

            assertTrue(passes,
                    String.format("Filter failed: Element '%s' remained but did not satisfy predicate.", current));

            it.Next();
        }

        EndTest();
    }

    /**
     * Optional: A test to verify that Filter actually modifies the container
     * (requires a setup where we KNOW something will be removed).
     */
    default void TestFilterRemovesItems(Predicate<Data> predicate) {
        BeginTest("Filter (Mutation Check)");
        long initialSize = ThisContainer().Size().ToLong();

        ThisContainer().Filter(predicate);

        assertTrue(ThisContainer().Size().ToLong() < initialSize,
                "Filter should have removed items but size remained the same.");
        EndTest();
    }

}
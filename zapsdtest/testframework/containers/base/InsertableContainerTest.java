package zapsdtest.testframework.containers.base;

import apsd.interfaces.containers.base.InsertableContainer;
import apsd.interfaces.containers.base.TraversableContainer;

import static org.junit.jupiter.api.Assertions.*;

public interface InsertableContainerTest<Data, Con extends InsertableContainer<Data>> extends ContainerTest<Con> {

    default void TestInsert(Data element, boolean shouldWork) {
        BeginTest("Insert");
        long initialSize = ThisContainer().Size().ToLong();
        boolean result = ThisContainer().Insert(element);

        if (shouldWork) {
            assertTrue(result, "Insert should return true for " + element);
            assertEquals(initialSize + 1, ThisContainer().Size().ToLong(),
                    "Size should increase by 1 after successful Insert");
        } else {
            assertFalse(result, "Insert should return false for " + element);
            assertEquals(initialSize, ThisContainer().Size().ToLong(),
                    "Size should not change after failed Insert");
        }
        EndTest();
    }

    default void TestInsertAll(TraversableContainer<Data> otherContainer, boolean shouldWork) {
        BeginTest("InsertAll");

        // GUARD: If we expect this to work, the source must typically not be empty.
        if (shouldWork && otherContainer.IsEmpty()) {
            fail("TEST SETUP ERROR: Cannot expect InsertAll to succeed (change collection) if input container is empty.");
        }

        long initialSize = ThisContainer().Size().ToLong();
        boolean result = ThisContainer().InsertAll(otherContainer);

        if (shouldWork) {
            assertTrue(result, "InsertAll should return true when items are added");
            // Note: We use > because we ensured otherContainer is not empty above
            assertTrue(ThisContainer().Size().ToLong() > initialSize,
                    "Size should increase after successful InsertAll");
        } else {
            assertFalse(result, "InsertAll should return false (no changes made)");
            assertEquals(initialSize, ThisContainer().Size().ToLong(),
                    "Size should not change after failed InsertAll");
        }
        EndTest();
    }

    default void TestInsertSome(TraversableContainer<Data> otherContainer, boolean shouldWork) {
        BeginTest("InsertSome");

        // GUARD: Same logic here.
        if (shouldWork && otherContainer.IsEmpty()) {
            fail("TEST SETUP ERROR: Cannot expect InsertSome to succeed if input container is empty.");
        }

        long initialSize = ThisContainer().Size().ToLong();
        boolean result = ThisContainer().InsertSome(otherContainer);

        if (shouldWork) {
            assertTrue(result, "InsertSome should return true");
            assertTrue(ThisContainer().Size().ToLong() > initialSize,
                    "Size should increase after successful InsertSome");
        } else {
            assertFalse(result, "InsertSome should return false");
            assertEquals(initialSize, ThisContainer().Size().ToLong(),
                    "Size should not change after failed InsertSome");
        }
        EndTest();
    }

}
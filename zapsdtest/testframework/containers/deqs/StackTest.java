package zapsdtest.testframework.containers.deqs;

import apsd.interfaces.containers.deqs.Stack;
import zapsdtest.testframework.containers.base.ClearableContainerTest;
import zapsdtest.testframework.containers.base.InsertableContainerTest;

import static org.junit.jupiter.api.Assertions.*;

public interface StackTest<Data, Con extends Stack<Data>> extends ClearableContainerTest<Con>, InsertableContainerTest<Data, Con> {

    default void TestTop(Data expectedElement) {
        BeginTest("Top (Peek)");

        // FIX: Only fail if the stack is empty AND we expected a non-null value.
        // If expectedElement is null, we allow the check (to verify Top() returns null on empty).
        if (ThisContainer().IsEmpty() && expectedElement != null) {
            fail("Setup Error: Cannot expect '" + expectedElement + "' from an empty stack.");
        }

        Data top = ThisContainer().Top();
        assertEquals(expectedElement, top, "Top should return " + expectedElement);
        EndTest();
    }

    default void TestPush(Data element) {
        BeginTest("Push");
        long initialSize = ThisContainer().Size().ToLong();

        ThisContainer().Push(element);

        // 1. Size Check
        assertEquals(initialSize + 1, ThisContainer().Size().ToLong(),
                "Size should increase by 1 after Push");

        // 2. Semantic Check
        assertEquals(element, ThisContainer().Top(),
                "Stack Violation: The element just pushed must immediately become Top()");

        EndTest();
    }

    default void TestPop(boolean expectEmpty) {
        BeginTest("Pop");
        long initialSize = ThisContainer().Size().ToLong();

        if (expectEmpty) {
            // Assuming safe failure (no-op)
            if (!ThisContainer().IsEmpty()) {
                fail("Test Setup Error: TestPop called with expectEmpty=true on non-empty stack");
            }
            ThisContainer().Pop();
            assertEquals(0, ThisContainer().Size().ToLong(), "Size should remain 0");
        } else {
            Data expectedRemoved = ThisContainer().Top();

            ThisContainer().Pop();

            assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                    "Size should decrease by 1 after Pop");

            if (!ThisContainer().IsEmpty()) {
                assertNotEquals(expectedRemoved, ThisContainer().Top(),
                        "Top() should change after Pop (unless duplicate data)");
            }
        }
        EndTest();
    }

    default void TestTopNPop(Data expectedElement, boolean expectEmpty) {
        BeginTest("TopNPop");
        long initialSize = ThisContainer().Size().ToLong();
        Data popped = ThisContainer().TopNPop();

        if (expectEmpty) {
            assertNull(popped, "TopNPop should return null on empty stack");
            assertEquals(0, ThisContainer().Size().ToLong(), "Size should remain 0");
        } else {
            assertEquals(expectedElement, popped, "TopNPop returned wrong element");
            assertEquals(initialSize - 1, ThisContainer().Size().ToLong(),
                    "Size should decrease by 1 after TopNPop");
        }
        EndTest();
    }

    default void TestLIFOProperties(Data first, Data second) {
        BeginTest("LIFO Order Verification");
        ThisContainer().Clear();

        ThisContainer().Push(first);
        ThisContainer().Push(second);

        assertEquals(second, ThisContainer().Top(), "Top should be the second element");

        Data out1 = ThisContainer().TopNPop();
        assertEquals(second, out1, "First popped element should be 'second'");

        assertEquals(first, ThisContainer().Top(), "Top should revert to 'first'");

        Data out2 = ThisContainer().TopNPop();
        assertEquals(first, out2, "Second popped element should be 'first'");

        assertTrue(ThisContainer().IsEmpty(), "Stack should be empty");
        EndTest();
    }
}
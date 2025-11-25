package zapsdtest.simpletest;

import apsd.classes.containers.collections.concretecollections.LLList;
import apsd.classes.containers.collections.concretecollections.VList;
import apsd.classes.containers.deqs.WQueue;
import apsd.classes.containers.deqs.WStack;
import apsd.classes.containers.sequences.DynVector;
import apsd.classes.utilities.Natural;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Additional Scenarios Tests")
public class AdditionalScenariosTest {

    @Nested
    @DisplayName("LLList Tests")
    class LLListTests {

        @Test
        @DisplayName("Single Element Insert and Remove")
        void testSingleElementInsertAndRemove() {
            LLList<String> list = new LLList<>();
            assertTrue(list.IsEmpty(), "List should be empty initially");

            list.Insert("A");
            assertFalse(list.IsEmpty(), "List should not be empty after insert");
            assertEquals(1, list.Size().ToLong(), "List size should be 1 after insert");

            list.Remove("A");
            assertTrue(list.IsEmpty(), "List should be empty after removing the only element");
            assertEquals(0, list.Size().ToLong(), "List size should be 0 after remove");
        }
    }

    @Nested
    @DisplayName("DynVector Capacity Tests")
    class DynVectorCapacityTests {

        @Test
        @DisplayName("Grow behavior verification")
        void testGrowBehavior() {
            // The default initial capacity is small (4). Inserting 5 elements forces a grow.
            DynVector<Integer> vector = new DynVector<>();
            int elementsToInsert = 5;

            for (int i = 0; i < elementsToInsert; i++) {
                vector.InsertAt(i, Natural.Of(i));
            }

            assertEquals(elementsToInsert, vector.Size().ToLong(), "Vector size should match number of insertions");
            for (int i = 0; i < elementsToInsert; i++) {
                assertEquals(i, (int) vector.GetAt(Natural.Of(i)), "Elements should be correct after grow");
            }
        }

        @Test
        @DisplayName("Shrink behavior verification")
        void testShrinkBehavior() {
            // Start with a large vector to ensure capacity is high (e.g., 16)
            DynVector<Integer> vector = new DynVector<>();
            int initialSize = 16;
            for (int i = 0; i < initialSize; i++) {
                vector.InsertAt(i, Natural.Of(i));
            }
            assertEquals(initialSize, vector.Size().ToLong());

            // Remove elements until the size is less than 1/4 of the capacity, which should trigger a shrink.
            // Removing 13 elements will leave 3, which is < 16/4.
            int elementsToRemove = 13;
            for (int i = 0; i < elementsToRemove; i++) {
                vector.AtNRemove(Natural.Of(vector.Size().ToLong() - 1));
            }

            int expectedSize = initialSize - elementsToRemove;
            assertEquals(expectedSize, vector.Size().ToLong(), "Vector size should be correct after removals");

            // Verify that the remaining elements are still intact
            for (int i = 0; i < expectedSize; i++) {
                assertEquals(i, (int) vector.GetAt(Natural.Of(i)), "Elements should be correct after shrink");
            }
        }
    }

    @Nested
    @DisplayName("Behavioral Tests")
    class BehavioralTests {

        @Test
        @DisplayName("WStack LIFO Behavior")
        void testWStackLIFO() {
            WStack<String> stack = new WStack<>();
            stack.Push("A");
            stack.Push("B");

            assertEquals("B", stack.TopNPop(), "Should pop B first (LIFO)");
            assertEquals("A", stack.TopNPop(), "Should pop A second");
            assertTrue(stack.IsEmpty(), "Stack should be empty after popping all elements");
        }

        @Test
        @DisplayName("WQueue FIFO Behavior")
        void testWQueueFIFO() {
            WQueue<String> queue = new WQueue<>();
            queue.Enqueue("A");
            queue.Enqueue("B");

            assertEquals("A", queue.HeadNDequeue(), "Should dequeue A first (FIFO)");
            assertEquals("B", queue.HeadNDequeue(), "Should dequeue B second");
            assertTrue(queue.IsEmpty(), "Queue should be empty after dequeuing all elements");
        }
    }

    @Nested
    @DisplayName("Cross-Implementation Tests")
    class CrossImplementationTests {

        @Test
        @DisplayName("VList and LLList Equality")
        void testVListAndLLListEquality() {
            VList<Integer> vlist = new VList<>();
            LLList<Integer> lllist = new LLList<>();

            vlist.Insert(1);
            vlist.Insert(5);
            vlist.Insert(2);

            lllist.Insert(1);
            lllist.Insert(5);
            lllist.Insert(2);

            assertTrue(vlist.IsEqual(lllist), "VList should be equal to LLList");
            assertTrue(lllist.IsEqual(vlist), "LLList should be equal to VList");
        }
    }
}

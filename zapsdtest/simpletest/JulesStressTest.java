package zapsdtest.simpletest;

import apsd.classes.containers.collections.concretecollections.LLSortedChain;
import apsd.classes.containers.collections.concretecollections.bases.VChainBase;
import apsd.classes.containers.sequences.DynCircularVector;
import apsd.classes.utilities.Natural;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Jules' Stress Tests")
public class JulesStressTest {

    @Nested
    @DisplayName("DynVector Stress Tests")
    class DynVectorStressTests {

        @Test
        @DisplayName("Rapid Growth and Shrinkage")
        void testRapidGrowthAndShrinkage() {
            apsd.classes.containers.sequences.DynVector<Integer> vector = new apsd.classes.containers.sequences.DynVector<>();
            int size = 1000;

            // Grow
            for (int i = 0; i < size; i++) {
                vector.InsertAt(i, Natural.Of(i));
            }
            assertEquals(size, vector.Size().ToLong());

            // Shrink
            for (int i = 0; i < size; i++) {
                vector.AtNRemove(Natural.ZERO);
            }
            assertEquals(0, vector.Size().ToLong());
        }

        @Test
        @DisplayName("Boundary Condition: Insertions")
        void testBoundaryInsertions() {
            apsd.classes.containers.sequences.DynVector<Integer> vector = new apsd.classes.containers.sequences.DynVector<>();
            int size = 1000;

            // Insert at the beginning
            for (int i = 0; i < size; i++) {
                vector.InsertAt(i, Natural.ZERO);
                assertEquals(i, (int) vector.GetAt(Natural.ZERO));
            }
            assertEquals(size, vector.Size().ToLong());

            // Insert at the end
            for (int i = 0; i < size; i++) {
                vector.InsertAt(i, vector.Size());
                assertEquals(i, (int) vector.GetAt(Natural.Of(vector.Size().ToLong() - 1)));
            }
            assertEquals(size * 2, vector.Size().ToLong());
        }
    }

    @Nested
    @DisplayName("DynCircularVector Stress Tests")
    class DynCircularVectorStressTests {

        @Test
        @DisplayName("Wrap-around Behavior")
        void testWrapAround() {
            DynCircularVector<Integer> vector = new DynCircularVector<>(Natural.Of(10));
            int capacity = 10;
            int iterations = 1000;

            // Fill the vector
            for (int i = 0; i < capacity; i++) {
                vector.InsertAt(i, Natural.Of(i));
            }

            // Force wrap-around by removing from the front and adding to the back
            for (int i = 0; i < iterations; i++) {
                assertEquals(i, (int) vector.AtNRemove(Natural.ZERO));
                vector.InsertAt(i + capacity, vector.Size());
                assertEquals(capacity, vector.Size().ToLong());
            }

            // Verify the final state
            for (int i = 0; i < capacity; i++) {
                assertEquals(iterations + i, (int) vector.GetAt(Natural.Of(i)));
            }
        }
    }

    @Nested
    @DisplayName("LLSortedChain Stress Tests")
    class LLSortedChainStressTests {

        @Test
        @DisplayName("Duplicate Elements")
        void testDuplicateElements() {
            LLSortedChain<Integer> chain = new LLSortedChain<>();
            int size = 1000;

            // Insert duplicates
            for (int i = 0; i < size; i++) {
                chain.Insert(i % 10);
            }
            assertEquals(size, chain.Size().ToLong());

            // Remove occurrences
            chain.RemoveOccurrences(5);
            assertEquals(size - (size / 10), chain.Size().ToLong());
        }

        @Test
        @DisplayName("Insertion Order")
        void testInsertionOrder() {
            LLSortedChain<Integer> chain = new LLSortedChain<>();
            int size = 1000;
            List<Integer> list = new ArrayList<>();
            for(int i = 0; i < size; i++) {
                list.add(i);
            }

            // Reverse-sorted insertion
            Collections.reverse(list);
            for(int i : list) {
                chain.Insert(i);
            }
            for(int i = 0; i < size; i++) {
                assertEquals(i, (int)chain.GetAt(Natural.Of(i)));
            }
        }
    }

    // Concrete implementation of VChainBase for testing purposes
    class ConcreteVChain<Data> extends VChainBase<Data> {
        public ConcreteVChain(apsd.interfaces.containers.sequences.DynVector<Data> vectorInstance) {
            super(vectorInstance);
        }

        @Override
        protected VChainBase<Data> NewChain(apsd.interfaces.containers.sequences.DynVector<Data> vec) {
            return new ConcreteVChain<>(vec);
        }

        @Override
        public boolean Insert(Data dat) {
            if (dat == null) {
                return false;
            }
            // Simple insertion at the end for testing purposes
            vec.InsertAt(dat, vec.Size());
            return true;
        }
    }

    @Nested
    @DisplayName("VChainBase Stress Tests")
    class VChainBaseStressTests {

        @Test
        @DisplayName("Filter Method")
        void testFilter() {
            apsd.classes.containers.sequences.DynVector<Integer> vector = new apsd.classes.containers.sequences.DynVector<>();
            int size = 1000;
            for (int i = 0; i < size; i++) {
                vector.InsertAt(i, Natural.Of(i));
            }
            ConcreteVChain<Integer> chain = new ConcreteVChain<>(vector);

            // Filter out even numbers
            chain.Filter(n -> n % 2 != 0);

            assertEquals(size / 2, chain.Size().ToLong());
            for (int i = 0; i < chain.Size().ToLong(); i++) {
                assertTrue(chain.GetAt(Natural.Of(i)) % 2 != 0);
            }
        }
    }
}

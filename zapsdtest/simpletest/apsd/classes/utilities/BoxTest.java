package zapsdtest.simpletest.apsd.classes.utilities;

import apsd.classes.utilities.Box;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Box Tests")
public class BoxTest {

    // --- Helpers ---

    private Box<String> createStringBox() {
        return new Box<>("Test");
    }

    // **** Test Constructors & Assignments *********************************** //

    @Nested
    @DisplayName("Constructors & Assignments")
    public class ConstructorsAssignmentsTests {

        @Test
        public void TestDefaultConstructor() {
            Box<String> box = new Box<>();
            assertNull(box.Get(), "Default constructor should initialize with null");
            assertTrue(box.IsNull(), "IsNull() should return true for default constructed box");
        }

        @Test
        public void TestParameterizedConstructor() {
            Box<String> box = new Box<>("initial");
            assertEquals("initial", box.Get(), "Parameterized constructor should set the value");
        }

        @Test
        public void TestCopyConstructor_NullSource() {
            // Cast is necessary to distinguish between Box(Box source) and Box(Data value)
            // if Data can be generic.
            assertThrows(NullPointerException.class, () -> {
                new Box<String>((Box<String>) null);
            }, "Copy constructor should throw NullPointerException if source box is null");
        }

        @Test
        public void TestCopyConstructor() {
            Box<String> original = new Box<>("original");
            Box<String> copy = new Box<>(original);

            assertEquals(original.Get(), copy.Get(), "Copy constructor should copy the value");
            assertNotSame(original, copy, "Copy should be a distinct object");

            original.Set("modified");
            assertEquals("original", copy.Get(), "Copy should be independent of original (Deep vs Shallow wrapper)");
        }

        @Test
        public void TestAssign_NullSource() {
            Box<String> target = new Box<>("target");
            assertThrows(NullPointerException.class, () -> {
                target.Assign(null);
            }, "Assign should throw NullPointerException for null source");
        }

        @Test
        public void TestAssign() {
            Box<String> target = new Box<>("target");
            Box<String> source = new Box<>("source");

            target.Assign(source);
            assertEquals("source", target.Get(), "Assign should copy the value from source");
        }

        /**
         * Critical Edge Case: Self Assignment (e.g., box.Assign(box))
         * This often causes bugs if the implementation clears the target before reading the source.
         */
        @Test
        public void TestAssign_Self() {
            Box<String> box = new Box<>("Self");
            assertDoesNotThrow(() -> box.Assign(box), "Self-assignment should be safe");
            assertEquals("Self", box.Get(), "Self-assignment should preserve value");
        }
    }

    // **** Test Object Methods *********************************************** //

    @Nested
    @DisplayName("Object Overrides")
    public class ObjectTests {

        @Test
        public void TestEquals_NullValues() {
            Box<String> box1 = new Box<>();
            Box<String> box2 = new Box<>();
            assertEquals(box1, box2, "Two empty boxes should be equal");
        }

        @Test
        public void TestEquals_SameValue() {
            Box<String> box1 = new Box<>("value");
            Box<String> box2 = new Box<>("value");
            assertEquals(box1, box2, "Boxes with same value should be equal");
            assertEquals(box1.hashCode(), box2.hashCode(), "Boxes with same value must have same hashCode");
        }

        @Test
        public void TestEquals_DifferentValues() {
            Box<String> box1 = new Box<>("value1");
            Box<String> box2 = new Box<>("value2");
            assertNotEquals(box1, box2, "Boxes with different values should not be equal");
        }

        @Test
        public void TestEquals_EdgeCases() {
            Box<String> box = new Box<>("A");
            assertNotEquals(null, box, "Box should not equal null");
            assertNotEquals("A", box, "Box should not equal a raw String (Type mismatch)");

            // Box with value vs Empty Box
            Box<String> empty = new Box<>();
            assertNotEquals(box, empty, "Populated box should not equal empty box");
        }

        @Test
        public void TestToString() {
            Box<String> box = new Box<>("Test");
            String str = box.toString();

            assertNotNull(str, "toString should not return null");
            assertTrue(str.contains("Test"), "toString should contain the inner value");
        }

        @Test
        public void TestToString_WithNull() {
            Box<String> box = new Box<>();
            String str = box.toString();
            assertNotNull(str, "toString should not crash on empty box");
        }

    }

    // **** Test Reference Interface ****************************************** //

    @Nested
    @DisplayName("Reference Interface")
    public class ReferenceInterfaceTests {

        @Test
        public void TestGet() {
            Box<String> box = createStringBox();
            assertEquals("Test", box.Get(), "Get() should return the stored value");
        }

        @Test
        public void TestGet_WhenEmpty() {
            Box<Object> box = new Box<>();
            assertNull(box.Get(), "Get() should return null for uninitialized box");
        }

        @Test
        public void TestIsNull() {
            Box<Object> emptyBox = new Box<>();
            assertTrue(emptyBox.IsNull(), "IsNull() should be true for empty box");

            Box<String> filledBox = createStringBox();
            assertFalse(filledBox.IsNull(), "IsNull() should be false for filled box");
        }
    }

    // **** Test MutableReference Interface *********************************** //

    @Nested
    @DisplayName("MutableReference Interface")
    public class MutableReferenceInterfaceTests {

        @Test
        public void TestSet() {
            Box<String> box = createStringBox();
            box.Set("New Value");
            assertEquals("New Value", box.Get(), "Get() should return the new value after Set(...)");
        }

        @Test
        public void TestSet_Null() {
            Box<String> box = createStringBox();
            box.Set(null);
            assertNull(box.Get(), "Get() should return null after Set(null)");
            assertTrue(box.IsNull(), "IsNull() should return true after Set(null)");
        }

        @Test
        public void TestGetNSet() {
            Box<Integer> box = new Box<>(42);

            // Action: Atomic Swap
            Integer oldValue = box.GetNSet(100);

            assertEquals(42, oldValue, "GetNSet should return the OLD value");
            assertEquals(100, box.Get(), "GetNSet should update to the NEW value");
        }

        @Test
        public void TestGetNSet_WithNulls() {
            Box<String> box = createStringBox(); // Contains "Test"

            String oldValue = box.GetNSet(null);

            assertEquals("Test", oldValue, "GetNSet should return old value");
            assertNull(box.Get(), "GetNSet(null) should clear the box");
        }

    }

}
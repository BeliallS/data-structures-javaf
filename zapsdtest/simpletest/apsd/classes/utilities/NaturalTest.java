package zapsdtest.simpletest.apsd.classes.utilities;

import apsd.classes.utilities.MutableNatural;
import apsd.classes.utilities.Natural;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Natural Tests")
public class NaturalTest {

    @Nested
    @DisplayName("Constructors")
    class Constructors {

        @Test
        void testLongConstructor() {
            Natural n = new Natural(10L);
            assertEquals(10L, n.ToLong());
        }

        @Test
        void testLongConstructorWithZero() {
            Natural n = new Natural(0L);
            assertEquals(0L, n.ToLong());
        }

        @Test
        void testLongConstructorWithNegative() {
            assertThrows(IllegalArgumentException.class, () -> new Natural(-1L));
        }

        @Test
        void testMutableNaturalConstructor() {
            MutableNatural mn = new MutableNatural(20L);
            Natural n = new Natural(mn);
            assertEquals(20L, n.ToLong());
        }

        @Test
        void testMutableNaturalConstructorWithNull() {
            assertThrows(NullPointerException.class, () -> new Natural((MutableNatural) null));
        }

        @Test
        void testNaturalCopyConstructor() {
            Natural n1 = new Natural(30L);
            Natural n2 = new Natural(n1);
            assertEquals(30L, n2.ToLong());
        }

        @Test
        void testNaturalCopyConstructorWithNull() {
            assertThrows(NullPointerException.class, () -> new Natural((Natural) null));
        }
    }

    @Nested
    @DisplayName("Boolean checks")
    class BooleanChecks {

        @Test
        void testIsZero() {
            assertTrue(Natural.ZERO.IsZero());
            assertFalse(Natural.ONE.IsZero());
        }

        @Test
        void testIsNotZero() {
            assertFalse(Natural.ZERO.IsNotZero());
            assertTrue(Natural.ONE.IsNotZero());
        }

        @Test
        void testIsOne() {
            assertTrue(Natural.ONE.IsOne());
            assertFalse(Natural.ZERO.IsOne());
        }

        @Test
        void testIsNotOne() {
            assertFalse(Natural.ONE.IsNotOne());
            assertTrue(Natural.ZERO.IsNotOne());
        }
    }

    @Nested
    @DisplayName("Arithmetic operations")
    class ArithmeticOperations {

        @Test
        void testIncrement() {
            Natural n = new Natural(5L);
            assertEquals(6L, n.Increment().ToLong());
        }

        @Test
        void testIncrementOverflow() {
            Natural n = new Natural(Long.MAX_VALUE);
            assertThrows(ArithmeticException.class, n::Increment);
        }

        @Test
        void testDecrement() {
            Natural n = new Natural(5L);
            assertEquals(4L, n.Decrement().ToLong());
        }

        @Test
        void testDecrementUnderflow() {
            assertThrows(ArithmeticException.class, Natural.ZERO::Decrement);
        }
    }

    @Nested
    @DisplayName("Conversions")
    class Conversions {

        @Test
        void testToLong() {
            Natural n = new Natural(100L);
            assertEquals(100L, n.ToLong());
        }

        @Test
        void testToMutableNatural() {
            Natural n = new Natural(100L);
            MutableNatural mn = n.ToMutableNatural();
            assertEquals(100L, mn.ToLong());
        }
    }

    @Nested
    @DisplayName("Comparisons")
    class Comparisons {

        @Test
        void testCompareTo() {
            Natural n1 = new Natural(10L);
            Natural n2 = new Natural(20L);
            Natural n3 = new Natural(10L);
            assertTrue(n1.compareTo(n2) < 0);
            assertTrue(n2.compareTo(n1) > 0);
            assertEquals(0, n1.compareTo(n3));
        }

        @Test
        void testEquals() {
            Natural n1 = new Natural(10L);
            Natural n2 = new Natural(10L);
            Natural n3 = new Natural(20L);
            assertEquals(n1, n2);
            assertNotEquals(n1, n3);
            assertNotEquals(n1, null);
            assertNotEquals(n1, new Object());
        }

        @Test
        void testHashCode() {
            Natural n1 = new Natural(10L);
            Natural n2 = new Natural(10L);
            assertEquals(n1.hashCode(), n2.hashCode());
        }
    }

    @Nested
    @DisplayName("String representation")
    class StringRepresentation {
        @Test
        void testToString() {
            Natural n = new Natural(123L);
            assertEquals("123", n.toString());
        }
    }

    @Nested
    @DisplayName("Factory methods")
    class FactoryMethods {

        @Test
        void testOfLong() {
            assertEquals(Natural.ZERO, Natural.Of(0L));
            assertEquals(Natural.ONE, Natural.Of(1L));
            assertEquals(new Natural(2L), Natural.Of(2L));
        }

        @Test
        void testOfMutableNatural() {
            assertEquals(Natural.ZERO, Natural.Of(new MutableNatural(0L)));
            assertEquals(Natural.ONE, Natural.Of(new MutableNatural(1L)));
            assertEquals(new Natural(2L), Natural.Of(new MutableNatural(2L)));
        }

        @Test
        void testOfNatural() {
            assertEquals(Natural.ZERO, Natural.Of(Natural.ZERO));
            assertEquals(Natural.ONE, Natural.Of(Natural.ONE));
            assertEquals(new Natural(2L), Natural.Of(new Natural(2L)));
        }
    }
}

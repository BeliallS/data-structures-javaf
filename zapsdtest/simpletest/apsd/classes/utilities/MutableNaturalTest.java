package zapsdtest.simpletest.apsd.classes.utilities;

import apsd.classes.utilities.MutableNatural;
import apsd.classes.utilities.Natural;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("MutableNatural Tests")
public class MutableNaturalTest {

    @Nested
    @DisplayName("Constructors and assignments")
    class ConstructorsAndAssignments {

        @Test
        void testDefaultConstructor() {
            MutableNatural mn = new MutableNatural();
            assertEquals(0L, mn.ToLong());
        }

        @Test
        void testLongConstructor() {
            MutableNatural mn = new MutableNatural(10L);
            assertEquals(10L, mn.ToLong());
        }

        @Test
        void testLongConstructorWithNegative() {
            assertThrows(IllegalArgumentException.class, () -> new MutableNatural(-1L));
        }

        @Test
        void testNaturalConstructor() {
            Natural n = new Natural(20L);
            MutableNatural mn = new MutableNatural(n);
            assertEquals(20L, mn.ToLong());
        }

        @Test
        void testNaturalConstructorWithNull() {
            assertThrows(NullPointerException.class, () -> new MutableNatural((Natural) null));
        }

        @Test
        void testMutableNaturalCopyConstructor() {
            MutableNatural mn1 = new MutableNatural(30L);
            MutableNatural mn2 = new MutableNatural(mn1);
            assertEquals(30L, mn2.ToLong());
        }

        @Test
        void testMutableNaturalCopyConstructorWithNull() {
            assertThrows(NullPointerException.class, () -> new MutableNatural((MutableNatural) null));
        }

        @Test
        void testAssignLong() {
            MutableNatural mn = new MutableNatural();
            mn.Assign(10L);
            assertEquals(10L, mn.ToLong());
        }

        @Test
        void testAssignNatural() {
            MutableNatural mn = new MutableNatural();
            mn.Assign(new Natural(20L));
            assertEquals(20L, mn.ToLong());
        }

        @Test
        void testAssignMutableNatural() {
            MutableNatural mn1 = new MutableNatural(30L);
            MutableNatural mn2 = new MutableNatural();
            mn2.Assign(mn1);
            assertEquals(30L, mn2.ToLong());
        }
    }

    @Nested
    @DisplayName("State-mutating methods")
    class StateMutatingMethods {

        @Test
        void testZero() {
            MutableNatural mn = new MutableNatural(10L);
            mn.Zero();
            assertEquals(0L, mn.ToLong());
        }

        @Test
        void testOne() {
            MutableNatural mn = new MutableNatural(10L);
            mn.One();
            assertEquals(1L, mn.ToLong());
        }

        @Test
        void testIncrement() {
            MutableNatural mn = new MutableNatural(5L);
            mn.Increment();
            assertEquals(6L, mn.ToLong());
        }

        @Test
        void testIncrementOverflow() {
            MutableNatural mn = new MutableNatural(Long.MAX_VALUE);
            assertThrows(ArithmeticException.class, mn::Increment);
        }

        @Test
        void testDecrement() {
            MutableNatural mn = new MutableNatural(5L);
            mn.Decrement();
            assertEquals(4L, mn.ToLong());
        }

        @Test
        void testDecrementUnderflow() {
            MutableNatural mn = new MutableNatural(0L);
            assertThrows(ArithmeticException.class, mn::Decrement);
        }

        @Test
        void testGetNIncrement() {
            MutableNatural mn = new MutableNatural(10L);
            Natural n = mn.GetNIncrement();
            assertEquals(10L, n.ToLong());
            assertEquals(11L, mn.ToLong());
        }

        @Test
        void testGetLongNIncrement() {
            MutableNatural mn = new MutableNatural(10L);
            long l = mn.GetLongNIncrement();
            assertEquals(10L, l);
            assertEquals(11L, mn.ToLong());
        }

        @Test
        void testGetNDecrement() {
            MutableNatural mn = new MutableNatural(10L);
            Natural n = mn.GetNDecrement();
            assertEquals(10L, n.ToLong());
            assertEquals(9L, mn.ToLong());
        }

        @Test
        void testGetLongNDecrement() {
            MutableNatural mn = new MutableNatural(10L);
            long l = mn.GetLongNDecrement();
            assertEquals(10L, l);
            assertEquals(9L, mn.ToLong());
        }
    }

    @Nested
    @DisplayName("Boolean checks")
    class BooleanChecks {

        @Test
        void testIsZero() {
            MutableNatural mn = new MutableNatural(0L);
            assertTrue(mn.IsZero());
            mn.Assign(1L);
            assertFalse(mn.IsZero());
        }

        @Test
        void testIsNotZero() {
            MutableNatural mn = new MutableNatural(1L);
            assertTrue(mn.IsNotZero());
            mn.Assign(0L);
            assertFalse(mn.IsNotZero());
        }

        @Test
        void testIsOne() {
            MutableNatural mn = new MutableNatural(1L);
            assertTrue(mn.IsOne());
            mn.Assign(0L);
            assertFalse(mn.IsOne());
        }

        @Test
        void testIsNotOne() {
            MutableNatural mn = new MutableNatural(0L);
            assertTrue(mn.IsNotOne());
            mn.Assign(1L);
            assertFalse(mn.IsNotOne());
        }
    }

    @Nested
    @DisplayName("Conversions")
    class Conversions {

        @Test
        void testToLong() {
            MutableNatural mn = new MutableNatural(100L);
            assertEquals(100L, mn.ToLong());
        }

        @Test
        void testToNatural() {
            MutableNatural mn = new MutableNatural(100L);
            Natural n = mn.ToNatural();
            assertEquals(100L, n.ToLong());
        }
    }

    @Nested
    @DisplayName("Object overrides")
    class ObjectOverrides {

        @Test
        void testEquals() {
            MutableNatural mn1 = new MutableNatural(10L);
            MutableNatural mn2 = new MutableNatural(10L);
            MutableNatural mn3 = new MutableNatural(20L);
            assertEquals(mn1, mn2);
            assertNotEquals(mn1, mn3);
            assertNotEquals(mn1, null);
            assertNotEquals(mn1, new Object());
        }

        @Test
        void testHashCode() {
            MutableNatural mn1 = new MutableNatural(10L);
            MutableNatural mn2 = new MutableNatural(10L);
            assertEquals(mn1.hashCode(), mn2.hashCode());
        }

        @Test
        void testToString() {
            MutableNatural mn = new MutableNatural(123L);
            assertEquals("123", mn.toString());
        }
    }

    @Nested
    @DisplayName("Factory methods")
    class FactoryMethods {

        @Test
        void testOfLong() {
            assertEquals(MutableNatural.ZERO, MutableNatural.Of(0L));
            assertEquals(MutableNatural.ONE, MutableNatural.Of(1L));
            assertEquals(new MutableNatural(2L), MutableNatural.Of(2L));
        }

        @Test
        void testOfNatural() {
            assertEquals(MutableNatural.ZERO, MutableNatural.Of(Natural.ZERO));
            assertEquals(MutableNatural.ONE, MutableNatural.Of(Natural.ONE));
            assertEquals(new MutableNatural(2L), MutableNatural.Of(new Natural(2L)));
        }

        @Test
        void testOfMutableNatural() {
            assertEquals(MutableNatural.ZERO, MutableNatural.Of(MutableNatural.ZERO));
            assertEquals(MutableNatural.ONE, MutableNatural.Of(MutableNatural.ONE));
            assertEquals(new MutableNatural(2L), MutableNatural.Of(new MutableNatural(2L)));
        }
    }
}

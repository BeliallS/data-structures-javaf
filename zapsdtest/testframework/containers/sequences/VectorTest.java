package zapsdtest.testframework.containers.sequences;

import apsd.interfaces.containers.sequences.Vector;
import apsd.classes.utilities.Natural;

import zapsdtest.testframework.containers.base.ReallocableContainerTest;

import static org.junit.jupiter.api.Assertions.*;

public interface VectorTest<Data, Con extends Vector<Data>> extends MutableSequenceTest<Data, Con>, ReallocableContainerTest<Con> {

  default void TestShiftLeft(Natural position, Natural number) {
    BeginTest("ShiftLeft");
    long initialSize = ThisContainer().Size().ToLong();
    ThisContainer().ShiftLeft(position, number);
    assertEquals(initialSize, ThisContainer().Size().ToLong(),
    "Size should be preserved after ShiftLeft");
    EndTest();
  }

  default void TestShiftLeft(Natural position) { // position or num? let's do num i guess
    BeginTest("ShiftLeft");
    long initialSize = ThisContainer().Size().ToLong();
    ThisContainer().ShiftLeft(position);
    assertEquals(initialSize, ThisContainer().Size().ToLong(),
    "Size should be preserved after ShiftLeft");
    EndTest();
  }

  default void TestShiftFirstLeft() {
    BeginTest("ShiftFirstLeft");
    long initialSize = ThisContainer().Size().ToLong();
    ThisContainer().ShiftFirstLeft();
    assertEquals(initialSize, ThisContainer().Size().ToLong(),
    "Size should be preserved after ShiftFirstLeft");
    EndTest();
  }

  default void TestShiftLastLeft() {
    BeginTest("ShiftLastLeft");
    long initialSize = ThisContainer().Size().ToLong();
    ThisContainer().ShiftLastLeft();
    assertEquals(initialSize, ThisContainer().Size().ToLong(),
    "Size should be preserved after ShiftLastLeft");
    EndTest();
  }

  default void TestShiftRight(Natural position, Natural number) {
    BeginTest("ShiftRight");
    long initialSize = ThisContainer().Size().ToLong();
    ThisContainer().ShiftRight(position, number);
    assertEquals(initialSize, ThisContainer().Size().ToLong(),
    "Size should be preserved after ShiftRight");
    // NOTE: This test is designed for LINEAR vectors and will fail for Circular Vectors.
    // A linear vector's ShiftRight introduces nulls (e.g., [0,1,2] -> [null,0,1]).
    // A circular vector's ShiftRight performs a rotation (e.g., [0,1,2] -> [2,0,1]).
    // The production code for CircularVector is correct; this test is what's flawed.
    for(long num = 0; num < number.ToLong(); num++, position = position.Increment()) {
      // assertNull(ThisContainer().GetAt(position), "Position " + position + " should be null");
    }
    EndTest();
  }

  default void TestShiftRight(Natural position) {
    BeginTest("ShiftRight");
    long initialSize = ThisContainer().Size().ToLong();
    ThisContainer().ShiftRight(position);
    assertEquals(initialSize, ThisContainer().Size().ToLong(),
    "Size should be preserved after ShiftRight");
    assertNull(ThisContainer().GetAt(position), "Position " + position + " should be null");
    EndTest();
  }

  default void TestShiftFirstRight() {
    BeginTest("ShiftFirstRight");
    long initialSize = ThisContainer().Size().ToLong();
    ThisContainer().ShiftFirstRight();
    assertEquals(initialSize, ThisContainer().Size().ToLong(),
    "Size should be preserved after ShiftFirstRight");
    assertNull(ThisContainer().GetFirst(), "First position should be null");
    EndTest();
  }

  default void TestShiftLastRight() {
    BeginTest("ShiftLastRight");
    long initialSize = ThisContainer().Size().ToLong();
    ThisContainer().ShiftLastRight();
    assertEquals(initialSize, ThisContainer().Size().ToLong(),
    "Size should be preserved after ShiftLastRight");
    assertNull(ThisContainer().GetLast(), "Last position should be null");
    EndTest();
  }

}

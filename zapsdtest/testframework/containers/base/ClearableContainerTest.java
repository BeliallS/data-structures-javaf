package zapsdtest.testframework.containers.base;

import apsd.interfaces.containers.base.ClearableContainer;

import static org.junit.jupiter.api.Assertions.*;

public interface ClearableContainerTest<Con extends ClearableContainer> extends ContainerTest<Con> {

  default void TestClear() {
    BeginTest("Clear");
    assertFalse(ThisContainer().IsEmpty(),
            "TEST SETUP ERROR: Container must be non-empty before calling TestClear helper");
    ThisContainer().Clear();
    assertTrue(ThisContainer().IsEmpty(), "Container should be empty after clear");
    assertTrue(ThisContainer().Size().IsZero(), "Size should be zero after clear");
    EndTest();
  }

  default void TestDoubleClear() {
    BeginTest("DoubleClear");
    ThisContainer().Clear();
    ThisContainer().Clear();
    assertFalse(ThisContainer().IsEmpty(),
            "TEST SETUP ERROR: Container must be non-empty before calling TestDoubleClear helper");
    assertTrue(ThisContainer().IsEmpty(), "Container should be empty after multiple clears");
    assertTrue(ThisContainer().Size().IsZero(), "Size should be zero after multiple clears");
    EndTest();
  }

}

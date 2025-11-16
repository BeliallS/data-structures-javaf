package zapsdtest.simpletest.apsd.classes.containers.sequences;

import apsd.classes.containers.sequences.CircularVector;
import apsd.classes.utilities.Natural;
import zapsdtest.simpletest.apsd.classes.containers.sequences.generic.XVectorITest;
import apsd.interfaces.containers.base.TraversableContainer;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CircularVectorITest extends XVectorITest {

    public CircularVectorITest() {
        System.out.println("**** CircularVectorI ***************************************");
        name = "01 - CircularVectorI";
    }

    @Override
    public void NewEmptyContainer() {
        container = new CircularVector<>();
    }

    @Override
    public CircularVector<Long> GetNewEmptyContainer() {
        return new CircularVector<>();
    }

    public CircularVector<Long> GetNewNonEmptyContainer(TraversableContainer<Long> con) {
        return new CircularVector<>(con);
    }

    @Override
    public void TestShiftRight(Natural position, Natural number) {
        BeginTest("ShiftRight (Circular)");
        long initialSize = ThisContainer().Size().ToLong();
        if (initialSize == 0) {
            EndTest();
            return;
        }
        Long lastElement = (Long) ThisContainer().GetAt(Natural.Of(initialSize - 1));

        ThisContainer().ShiftRight(position, number);

        assertEquals(initialSize, ThisContainer().Size().ToLong(), "Size should be preserved after ShiftRight");

        if (position.ToLong() < initialSize) {
            Long originalElement = (Long) ThisContainer().GetAt(position);
            ThisContainer().ShiftRight(position, Natural.Of(1));
            assertEquals(originalElement, ThisContainer().GetAt(Natural.Of(position.ToLong() + 1)), "Element at position " + position + " should be shifted to the right.");
        }
        EndTest();
    }
}

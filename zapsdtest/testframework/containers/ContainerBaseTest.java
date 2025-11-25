package zapsdtest.testframework.containers;

import apsd.interfaces.containers.base.Container;
import zapsdtest.testframework.containers.base.ContainerTest;

import org.junit.jupiter.api.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.DisplayName.class)
abstract public class ContainerBaseTest<Con extends Container> implements ContainerTest<Con> {

    protected Con container = null;
    protected String name = this.getClass().getSimpleName();
    protected int unittestnum = 0;

    @Override
    public Con ThisContainer() { return container; }

    protected void AddTest(int num) { unittestnum += num; }

    @Override
    public void BeginTest(String str) { System.out.print("   Test " + str + ": "); }

    @Override
    public void EndTest() { System.out.println("Ok!"); }

    // --- THE FACTORY METHOD ---
    // Defined here once. Returns 'Con' (e.g., Set<Long>, RBTree<String>)
    abstract public Con GetNewEmptyContainer();

    abstract public void NewEmptyContainer();
    abstract public void NewNonEmptyContainer();

    @BeforeAll
    void BeforeAll() { System.out.println("=== Suite: " + name + " ==="); }

    @BeforeEach
    void BeforeEach() {
        container = null;
        unittestnum = 0;
    }
}
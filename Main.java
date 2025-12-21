
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.sequences.DynVector;
import apsd.interfaces.containers.sequences.Vector;

public class Main {
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("      STARTING MANUAL DATA STRUCTURE TESTS");
        System.out.println("=================================================\n");

        try {
            testVectors();
            testLists();
            testSortedChains();
            testStacksAndQueues();
            testSets();

            System.out.println("\n=================================================");
            System.out.println("      ALL MANUAL TESTS COMPLETED");
            System.out.println("=================================================");
        } catch (Exception e) {
            System.err.println("CRITICAL FAILURE IN TESTS:");
            e.printStackTrace();
        }
    }

    private static void log(String msg) {
        System.out.println("[TEST] " + msg);
    }

    private static void check(boolean condition, String msg) {
        if (condition) {
            System.out.println("  [PASS] " + msg);
        } else {
            System.err.println("  [FAIL] " + msg);
            throw new RuntimeException("Assertion failed: " + msg);
        }
    }

    // =========================================================================
    // VECTORS
    // =========================================================================
    private static void testVectors() {
        log(">>> Testing Vectors...");

        // 1. DynVector
        log("Testing DynVector...");
        // Use Fully Qualified Name for the Concrete Class
        DynVector<Integer> dynVec = new apsd.classes.containers.sequences.DynVector<>();
        check(dynVec.Size().ToLong() == 0, "Initial size is 0");

        dynVec.InsertAt(10, Natural.ZERO);
        dynVec.InsertAt(20, Natural.ONE);
        dynVec.InsertAt(30, Natural.Of(2));
        check(dynVec.Size().ToLong() == 3, "Size is 3 after inserts");
        check(dynVec.GetAt(Natural.ZERO) == 10, "Element 0 is 10");
        check(dynVec.GetAt(Natural.ONE) == 20, "Element 1 is 20");
        check(dynVec.GetAt(Natural.Of(2)) == 30, "Element 2 is 30");

        // Test ShiftLastRight (The one we fixed!)
        log("Testing DynVector.ShiftLastRight...");
        Integer lastVal = dynVec.GetAt(Natural.Of(2));
        dynVec.ShiftLastRight();
        check(dynVec.Size().ToLong() == 4, "Size increased to 4 after ShiftLastRight");
        check(dynVec.GetAt(Natural.Of(3)) == lastVal, "Last element was preserved at new last index");
        check(dynVec.GetAt(Natural.Of(2)) == null, "Previous last index is now null");

        // 2. DynCircularVector
        log("Testing DynCircularVector...");
        // Use Fully Qualified Name for the Concrete Class
        DynVector<Integer> circVec = new apsd.classes.containers.sequences.DynCircularVector<>();
        circVec.InsertAt(1, Natural.ZERO);
        circVec.InsertAt(2, Natural.ONE);
        check(circVec.Size().ToLong() == 2, "CircularVector size is 2");
        check(circVec.GetAt(Natural.ZERO) == 1, "Elem 0 is 1");

        // Test ShiftLastRight on Circular
        log("Testing DynCircularVector.ShiftLastRight...");
        Integer circLast = circVec.GetAt(Natural.ONE);
        circVec.ShiftLastRight();
        check(circVec.Size().ToLong() == 3, "Size increased to 3");
        check(circVec.GetAt(Natural.Of(2)) == circLast, "Last element preserved");
        check(circVec.GetAt(Natural.ONE) == null, "Gap created");

        log("Vector tests passed.\n");
    }

    // =========================================================================
    // LISTS
    // =========================================================================
    private static void testLists() {
        log(">>> Testing Lists...");

        // 1. VList (Vector-based List)
        log("Testing VList...");
        apsd.classes.containers.collections.concretecollections.VList<String> vList = new apsd.classes.containers.collections.concretecollections.VList<>();
        vList.Insert("Hello");
        vList.Insert("World");
        check(vList.Size().ToLong() == 2, "VList size is 2");
        check(vList.Exists("Hello"), "VList contains 'Hello'");

        vList.Remove("Hello");
        check(!vList.Exists("Hello"), "VList removed 'Hello'");
        check(vList.Size().ToLong() == 1, "VList size is 1");

        // 2. LLList (Linked-List based List)
        log("Testing LLList...");
        apsd.classes.containers.collections.concretecollections.LLList<String> lList = new apsd.classes.containers.collections.concretecollections.LLList<>();
        lList.InsertFirst("First");
        lList.InsertLast("Last");
        check(lList.GetFirst().equals("First"), "GetFirst is 'First'");
        check(lList.GetLast().equals("Last"), "GetLast is 'Last'");

        lList.RemoveFirst();
        check(lList.Size().ToLong() == 1, "LLList size is 1 after RemoveFirst");
        check(lList.GetFirst().equals("Last"), "Remaining element is 'Last'");

        log("List tests passed.\n");
    }

    // =========================================================================
    // SORTED CHAINS
    // =========================================================================
    private static void testSortedChains() {
        log(">>> Testing Sorted Chains...");

        // 1. VSortedChain
        log("Testing VSortedChain...");
        apsd.classes.containers.collections.concretecollections.VSortedChain<Integer> vSorted = new apsd.classes.containers.collections.concretecollections.VSortedChain<>();
        vSorted.Insert(5);
        vSorted.Insert(1);
        vSorted.Insert(10);

        check(vSorted.GetFirst() == 1, "First is min (1)");
        check(vSorted.GetLast() == 10, "Last is max (10)");

        // 2. LLSortedChain
        log("Testing LLSortedChain...");
        apsd.classes.containers.collections.concretecollections.LLSortedChain<Integer> lSorted = new apsd.classes.containers.collections.concretecollections.LLSortedChain<>();
        lSorted.Insert(50);
        lSorted.Insert(10);
        lSorted.Insert(30);

        check(lSorted.GetFirst() == 10, "First is min (10)");

        log("Sorted Chain tests passed.\n");
    }

    // =========================================================================
    // STACKS & QUEUES
    // =========================================================================
    private static void testStacksAndQueues() {
        log(">>> Testing Stacks & Queues...");

        // 1. WStack
        log("Testing WStack...");
        apsd.classes.containers.deqs.WStack<Integer> stack = new apsd.classes.containers.deqs.WStack<>();
        stack.Push(1);
        stack.Push(2);
        check(stack.Top() == 2, "Stack Top is 2 (LIFO)");
        stack.Pop();
        check(stack.Top() == 1, "Stack Top is 1 after Pop");

        // 2. WQueue
        log("Testing WQueue...");
        apsd.classes.containers.deqs.WQueue<Integer> queue = new apsd.classes.containers.deqs.WQueue<>();
        queue.Enqueue(1);
        queue.Enqueue(2);
        check(queue.Head() == 1, "Queue Head is 1 (FIFO)");
        queue.Dequeue();
        check(queue.Head() == 2, "Queue Head is 2 after Dequeue");

        log("Stack & Queue tests passed.\n");
    }

    // =========================================================================
    // SETS
    // =========================================================================
    private static void testSets() {
        log(">>> Testing Sets...");

        // 1. WSet
        log("Testing WSet...");
        apsd.classes.containers.collections.abstractcollections.WSet<String> set = new apsd.classes.containers.collections.abstractcollections.WSet<>();
        check(set.Insert("A"), "Inserted A");
        check(set.Insert("B"), "Inserted B");
        check(!set.Insert("A"), "Failed to insert duplicate A");
        check(set.Size().ToLong() == 2, "Set size is 2");

        // 2. WOrderedSet
        log("Testing WOrderedSet...");
        apsd.classes.containers.collections.abstractcollections.WOrderedSet<Integer> oSet = new apsd.classes.containers.collections.abstractcollections.WOrderedSet<>();
        oSet.Insert(5);
        oSet.Insert(1);
        check(oSet.Exists(1), "OrderedSet has 1");
        check(oSet.Exists(5), "OrderedSet has 5");
        check(!oSet.Insert(1), "Duplicate insert failed");

        log("Set tests passed.\n");
    }
}

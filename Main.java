
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.sequences.DynVector;
import apsd.interfaces.containers.sequences.Vector;
import apsd.interfaces.containers.collections.List;
import apsd.interfaces.containers.collections.SortedChain;
import apsd.interfaces.containers.deqs.Stack;
import apsd.interfaces.containers.deqs.Queue;
import apsd.interfaces.containers.collections.Set;
import apsd.interfaces.containers.collections.OrderedSet;
import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("      COMPREHENSIVE MANUAL DATA STRUCTURE TESTS");
        System.out.println("=================================================\n");

        try {
            // 1. Vectors
            testDynVector(new apsd.classes.containers.sequences.DynVector<>(), "DynVector");
            testDynVector(new apsd.classes.containers.sequences.DynCircularVector<>(), "DynCircularVector");

            // 2. Lists
            testList(new apsd.classes.containers.collections.concretecollections.VList<>(), "VList");
            testList(new apsd.classes.containers.collections.concretecollections.LLList<>(), "LLList");

            // 3. Sorted Chains
            testSortedChain(new apsd.classes.containers.collections.concretecollections.VSortedChain<>(), "VSortedChain");
            testSortedChain(new apsd.classes.containers.collections.concretecollections.LLSortedChain<>(), "LLSortedChain");

            // 4. Stacks & Queues
            testStack(new apsd.classes.containers.deqs.WStack<>(), "WStack");
            testQueue(new apsd.classes.containers.deqs.WQueue<>(), "WQueue");

            // 5. Sets
            testSet(new apsd.classes.containers.collections.abstractcollections.WSet<>(), "WSet");
            testOrderedSet(new apsd.classes.containers.collections.abstractcollections.WOrderedSet<>(), "WOrderedSet");

            System.out.println("\n=================================================");
            System.out.println("      ALL TESTS PASSED SUCCESSFULLY");
            System.out.println("=================================================");
        } catch (Exception e) {
            System.err.println("CRITICAL FAILURE:");
            e.printStackTrace();
            System.exit(1);
        }
    }

    private static void log(String msg) {
        System.out.println("[TEST] " + msg);
    }

    private static void check(boolean condition, String msg) {
        if (condition) {
            // System.out.println("  [PASS] " + msg); // Uncomment for verbose output
        } else {
            System.err.println("  [FAIL] " + msg);
            throw new RuntimeException("Assertion failed: " + msg);
        }
    }

    // =========================================================================
    // 1. DYNAMIC VECTOR TESTS
    // =========================================================================
    private static void testDynVector(DynVector<Integer> vec, String name) {
        log(">>> Testing " + name + "...");

        // Basic Insert/Get/Size
        vec.InsertAt(10, Natural.ZERO);
        vec.InsertAt(20, Natural.ONE);
        vec.InsertAt(30, Natural.Of(2));
        check(vec.Size().ToLong() == 3, "Size after 3 inserts");
        check(vec.GetAt(Natural.ZERO) == 10, "Idx 0 is 10");
        check(vec.GetAt(Natural.ONE) == 20, "Idx 1 is 20");
        check(vec.GetAt(Natural.Of(2)) == 30, "Idx 2 is 30");

        // SetAt
        vec.SetAt(99, Natural.ONE);
        check(vec.GetAt(Natural.ONE) == 99, "SetAt updated value");

        // AtNRemove (Remove at index)
        Integer removed = vec.AtNRemove(Natural.ONE);
        check(removed == 99, "AtNRemove returned correct value");
        check(vec.Size().ToLong() == 2, "Size reduced after remove");
        check(vec.GetAt(Natural.ZERO) == 10, "Idx 0 remains 10");
        check(vec.GetAt(Natural.ONE) == 30, "Idx 1 is now 30 (shifted)");

        // Expand/Reduce
        vec.Expand(Natural.Of(2));
        check(vec.Size().ToLong() == 4, "Size expanded to 4");
        check(vec.GetAt(Natural.Of(2)) == null, "Expanded slot is null");
        vec.Reduce(Natural.Of(2));
        check(vec.Size().ToLong() == 2, "Size reduced back to 2");

        // Shift Right / Last Right (The specific bug fix case)
        vec.InsertAt(40, Natural.Of(2)); // Append 40. Vec: [10, 30, 40]
        check(vec.Size().ToLong() == 3, "Setup for Shift test");

        Integer lastVal = vec.GetLast(); // 40
        vec.ShiftLastRight();
        // Expected: [10, 30, null, 40]
        check(vec.Size().ToLong() == 4, "ShiftLastRight increased size");
        check(vec.GetLast() == lastVal, "Last value preserved");
        check(vec.GetAt(Natural.Of(2)) == null, "Gap created at previous last");

        // Shift Left
        // Vec: [10, 30, null, 40]
        vec.ShiftLeft(Natural.Of(2), Natural.ONE);
        // Expected: [10, 30, 40]
        check(vec.Size().ToLong() == 3, "ShiftLeft reduced size");
        check(vec.GetAt(Natural.Of(2)) == 40, "Value shifted left");

        // Clear
        vec.Clear();
        check(vec.Size().ToLong() == 0, "Cleared size is 0");
        check(vec.IsEmpty(), "Is empty");

        log(name + " tests passed.");
    }

    // =========================================================================
    // 2. LIST TESTS
    // =========================================================================
    private static void testList(List<String> list, String name) {
        log(">>> Testing " + name + "...");

        // Insert / InsertLast / InsertFirst
        list.Insert("A"); // Default (usually InsertFirst or InsertLast depending on impl, List interface says InsertFirst by default)
        list.InsertLast("B");
        list.InsertFirst("C");
        // Expected: C, A, B (assuming Insert adds to head) OR A, B...
        // Let's rely on explicit First/Last checks

        check(list.GetFirst().equals("C"), "First is C");
        check(list.GetLast().equals("B"), "Last is B");
        check(list.Size().ToLong() == 3, "Size is 3");
        check(list.Exists("A"), "Exists A");

        // GetNSetFirst
        String oldFirst = list.GetNSetFirst("Z");
        check(oldFirst.equals("C"), "GetNSetFirst returned old first");
        check(list.GetFirst().equals("Z"), "New first is Z");

        // FirstNRemove / RemoveFirst
        String remFirst = list.FirstNRemove();
        check(remFirst.equals("Z"), "Removed Z");
        check(list.Size().ToLong() == 2, "Size 2");

        // Remove (by value)
        list.Remove("B");
        check(list.Size().ToLong() == 1, "Size 1");
        check(!list.Exists("B"), "B removed");

        list.Clear();
        check(list.IsEmpty(), "List cleared");

        log(name + " tests passed.");
    }

    // =========================================================================
    // 3. SORTED CHAIN TESTS
    // =========================================================================
    private static void testSortedChain(SortedChain<Integer> chain, String name) {
        log(">>> Testing " + name + "...");

        chain.Insert(50);
        chain.Insert(10);
        chain.Insert(30);
        chain.Insert(100);
        // Order: 10, 30, 50, 100

        check(chain.Size().ToLong() == 4, "Size 4");
        check(chain.GetFirst() == 10, "Min is 10");
        check(chain.GetLast() == 100, "Max is 100");

        // Min/Max methods
        check(chain.Min() == 10, "Min() works");
        check(chain.Max() == 100, "Max() works");

        // Search Predecessor/Successor
        // Predecessor of 40 should be 30
        check(chain.Predecessor(40) == 30, "Predecessor of 40 is 30");
        // Successor of 40 should be 50
        check(chain.Successor(40) == 50, "Successor of 40 is 50");

        // Remove Min/Max
        chain.RemoveMin(); // Remove 10
        check(chain.Min() == 30, "New min is 30");
        chain.RemoveMax(); // Remove 100
        check(chain.Max() == 50, "New max is 50");

        // Exists
        check(chain.Exists(30), "30 exists");
        check(!chain.Exists(10), "10 removed");

        chain.Clear();
        log(name + " tests passed.");
    }

    // =========================================================================
    // 4. STACK TESTS
    // =========================================================================
    private static void testStack(Stack<String> stack, String name) {
        log(">>> Testing " + name + "...");

        stack.Push("A");
        stack.Push("B");
        check(stack.Top().equals("B"), "Top is B");

        stack.Pop();
        check(stack.Top().equals("A"), "Top is A after pop");

        // TopNPop
        String val = stack.TopNPop();
        check(val.equals("A"), "TopNPop returned A");
        check(stack.IsEmpty(), "Stack empty");

        // SwapTop
        stack.Push("X");
        stack.SwapTop("Y");
        check(stack.Top().equals("Y"), "SwapTop replaced X with Y");

        // TopNSwap
        String old = stack.TopNSwap("Z");
        check(old.equals("Y"), "TopNSwap returned Y");
        check(stack.Top().equals("Z"), "Top is now Z");

        stack.Clear();
        log(name + " tests passed.");
    }

    // =========================================================================
    // 5. QUEUE TESTS
    // =========================================================================
    private static void testQueue(Queue<String> q, String name) {
        log(">>> Testing " + name + "...");

        q.Enqueue("1");
        q.Enqueue("2");
        q.Enqueue("3");

        check(q.Head().equals("1"), "Head is 1");

        q.Dequeue();
        check(q.Head().equals("2"), "Head is 2 after dequeue");

        // HeadNDequeue
        String val = q.HeadNDequeue();
        check(val.equals("2"), "HeadNDequeue returned 2");
        check(q.Head().equals("3"), "Head is 3");

        q.Clear();
        check(q.IsEmpty(), "Queue cleared");
        log(name + " tests passed.");
    }

    // =========================================================================
    // 6. SET TESTS (Set & OrderedSet)
    // =========================================================================
    private static void testSet(Set<String> set, String name) {
        log(">>> Testing " + name + "...");

        set.Insert("A");
        set.Insert("B");
        check(set.Size().ToLong() == 2, "Size 2");
        check(!set.Insert("A"), "Duplicate insert returned false");

        check(set.Exists("A"), "Exists A");

        // Difference
        apsd.classes.containers.collections.abstractcollections.WSet<String> other = new apsd.classes.containers.collections.abstractcollections.WSet<>();
        other.Insert("A");

        set.Difference(other); // Remove elements found in 'other' (A)
        check(!set.Exists("A"), "A removed by difference");
        check(set.Exists("B"), "B remains");

        set.Clear();
        log(name + " tests passed.");
    }

    private static void testOrderedSet(OrderedSet<Integer> set, String name) {
        log(">>> Testing " + name + "...");

        set.Insert(20);
        set.Insert(10);
        set.Insert(30);

        // Ordered properties
        check(set.Min() == 10, "Min is 10");
        check(set.Max() == 30, "Max is 30");

        check(set.Predecessor(25) == 20, "Predecessor of 25 is 20");
        check(set.Successor(25) == 30, "Successor of 25 is 30");

        set.RemoveMin();
        check(set.Min() == 20, "New min 20");

        set.Clear();
        log(name + " tests passed.");
    }
}

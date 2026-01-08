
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
        System.out.println("      EXHAUSTIVE MANUAL DATA STRUCTURE TESTS");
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
        if (!condition) {
            System.err.println("  [FAIL] " + msg);
            throw new RuntimeException("Assertion failed: " + msg);
        }
    }

    // =========================================================================
    // 1. DYNAMIC VECTOR TESTS (Extended)
    // =========================================================================
    private static void testDynVector(DynVector<Integer> vec, String name) {
        log(">>> Testing " + name + "...");

        // Basic Insert/Get/Size
        vec.InsertAt(10, Natural.ZERO);
        vec.InsertAt(20, Natural.ONE);
        vec.InsertAt(30, Natural.Of(2)); // [10, 20, 30]
        check(vec.Size().ToLong() == 3, "Size is 3");

        // SubVector
        DynVector<Integer> sub = vec.SubVector(Natural.ONE, Natural.Of(2)); // [20, 30]
        check(sub.Size().ToLong() == 2, "SubVector size is 2");
        check(sub.GetAt(Natural.ZERO) == 20, "SubVector[0] is 20");
        check(sub.GetAt(Natural.ONE) == 30, "SubVector[1] is 30");

        // Shift Functions
        // Reset: [10, 20, 30]

        // ShiftFirstLeft
        vec.ShiftFirstLeft(); // [20, 30]
        check(vec.Size().ToLong() == 2, "ShiftFirstLeft reduced size");
        check(vec.GetAt(Natural.ZERO) == 20, "First is 20");

        // ShiftFirstRight
        vec.ShiftFirstRight(); // [null, 20, 30]
        check(vec.Size().ToLong() == 3, "ShiftFirstRight expanded");
        check(vec.GetAt(Natural.ZERO) == null, "First is null");

        // ShiftLastLeft
        vec.ShiftLastLeft(); // [null, 20] (Last '30' removed)
        check(vec.Size().ToLong() == 2, "ShiftLastLeft reduced");
        check(vec.GetLast() == 20, "Last is 20");

        // ShiftLastRight (The fixed method)
        vec.ShiftLastRight(); // [null, 20, null] -> NO, wait.
        // [null, 20]. ShiftLastRight -> [null, 20, null] (Expands gap at old last pos?)
        // Logic: ShiftRight(Size-1, 1).
        // Index 1 (val 20) moves to Index 2. Gap at Index 1.
        // Result: [null, null, 20]
        check(vec.Size().ToLong() == 3, "ShiftLastRight expanded");
        check(vec.GetLast() == 20, "Last is 20 (preserved)");
        check(vec.GetAt(Natural.ONE) == null, "Gap at previous last");

        // Generic ShiftRight(pos, num)
        vec.Clear();
        vec.InsertAt(1, Natural.ZERO);
        vec.InsertAt(2, Natural.ONE);
        vec.InsertAt(3, Natural.Of(2)); // [1, 2, 3]
        vec.ShiftRight(Natural.ONE, Natural.ONE); // [1, null, 2, 3]
        check(vec.Size().ToLong() == 4, "Generic ShiftRight expanded");
        check(vec.GetAt(Natural.ONE) == null, "Gap created");
        check(vec.GetAt(Natural.Of(2)) == 2, "Element shifted");

        // Generic ShiftLeft(pos, num)
        vec.ShiftLeft(Natural.ONE, Natural.ONE); // [1, 2, 3]
        check(vec.Size().ToLong() == 3, "Generic ShiftLeft reduced");
        check(vec.GetAt(Natural.ONE) == 2, "Element shifted back");

        vec.Clear();
        log(name + " tests passed.");
    }

    // =========================================================================
    // 2. LIST TESTS (Extended)
    // =========================================================================
    private static void testList(List<String> list, String name) {
        log(">>> Testing " + name + "...");

        list.InsertLast("A");
        list.InsertLast("B");
        list.InsertLast("C"); // [A, B, C]

        // SetAt
        list.SetAt("X", Natural.ONE); // [A, X, C]
        check(list.GetAt(Natural.ONE).equals("X"), "SetAt updated value");

        // GetNSetLast
        String oldLast = list.GetNSetLast("Z"); // [A, X, Z], ret C
        check(oldLast.equals("C"), "GetNSetLast returned C");
        check(list.GetLast().equals("Z"), "New last is Z");

        // SubList
        List<String> sub = list.SubList(Natural.ZERO, Natural.ONE); // [A, X]
        check(sub.Size().ToLong() == 2, "SubList size 2");
        check(sub.GetLast().equals("X"), "SubList last is X");

        // RemoveLast / LastNRemove
        list.RemoveLast(); // [A, X]
        check(list.Size().ToLong() == 2, "RemoveLast reduced size");
        check(list.GetLast().equals("X"), "New last is X");

        String val = list.LastNRemove(); // [A], ret X
        check(val.equals("X"), "LastNRemove returned X");
        check(list.Size().ToLong() == 1, "Size is 1");

        list.Clear();
        log(name + " tests passed.");
    }

    // =========================================================================
    // 3. SORTED CHAIN TESTS (Extended)
    // =========================================================================
    private static void testSortedChain(SortedChain<Integer> chain, String name) {
        log(">>> Testing " + name + "...");

        chain.Insert(10);
        chain.Insert(50);
        chain.Insert(30); // [10, 30, 50]

        // Search
        check(chain.Search(30).ToLong() == 1, "Search 30 found at index 1");

        // RemovePredecessor
        // Pred of 50 is 30.
        chain.RemovePredecessor(50); // Removes 30. [10, 50]
        check(chain.Size().ToLong() == 2, "RemovePredecessor reduced size");
        check(!chain.Exists(30), "30 removed");

        // RemoveSuccessor
        // Succ of 10 is 50.
        chain.RemoveSuccessor(10); // Removes 50. [10]
        check(chain.Size().ToLong() == 1, "RemoveSuccessor reduced size");
        check(!chain.Exists(50), "50 removed");

        // Intersection
        SortedChain<Integer> other = new apsd.classes.containers.collections.concretecollections.VSortedChain<>();
        other.Insert(10);
        other.Insert(20);

        chain.Insert(20);
        chain.Insert(5); // Chain: [5, 10, 20]
        // Other: [10, 20]

        chain.Intersection(other); // Should keep [10, 20]
        check(chain.Size().ToLong() == 2, "Intersection size");
        check(chain.Exists(10) && chain.Exists(20), "Intersection preserved elements");
        check(!chain.Exists(5), "Intersection removed unique elements");

        chain.Clear();
        log(name + " tests passed.");
    }

    // =========================================================================
    // 4. STACK & QUEUE TESTS (Extended)
    // =========================================================================
    private static void testStack(Stack<String> stack, String name) {
        log(">>> Testing " + name + "...");
        stack.Push("A");
        stack.Push("B");

        stack.SwapTop("C"); // [A, C]
        check(stack.Top().equals("C"), "SwapTop works");

        String old = stack.TopNSwap("D"); // [A, D], ret C
        check(old.equals("C"), "TopNSwap returned old");
        check(stack.Top().equals("D"), "TopNSwap set new");

        stack.Clear();
        log(name + " tests passed.");
    }

    private static void testQueue(Queue<String> q, String name) {
        log(">>> Testing " + name + "...");
        q.Enqueue("A");
        q.Enqueue("B");

        String head = q.HeadNDequeue(); // ret A, [B]
        check(head.equals("A"), "HeadNDequeue returned A");
        check(q.Head().equals("B"), "New Head is B");

        q.Clear();
        log(name + " tests passed.");
    }

    // =========================================================================
    // 5. SET TESTS (Extended)
    // =========================================================================
    private static void testSet(Set<String> set, String name) {
        log(">>> Testing " + name + "...");
        set.Insert("A");
        set.Insert("B");

        // Remove
        check(set.Remove("A"), "Remove A returned true");
        check(!set.Exists("A"), "A gone");

        // Union
        Set<String> other = new apsd.classes.containers.collections.abstractcollections.WSet<>();
        other.Insert("B");
        other.Insert("C");

        set.Union(other); // [B, C]
        check(set.Exists("C"), "Union added C");
        check(set.Size().ToLong() == 2, "Size is 2 (B duplicates merged)");

        // Intersection
        Set<String> other2 = new apsd.classes.containers.collections.abstractcollections.WSet<>();
        other2.Insert("B");

        set.Intersection(other2); // [B]
        check(set.Size().ToLong() == 1, "Intersection reduced size");
        check(set.Exists("B"), "B preserved");
        check(!set.Exists("C"), "C removed");

        // IsEqual
        check(set.IsEqual(other2), "IsEqual true");
        other2.Insert("Z");
        check(!set.IsEqual(other2), "IsEqual false");

        set.Clear();
        log(name + " tests passed.");
    }

    private static void testOrderedSet(OrderedSet<Integer> set, String name) {
        log(">>> Testing " + name + "...");
        set.Insert(10);
        set.Insert(20);
        set.Insert(30);

        // RemoveMax
        set.RemoveMax(); // [10, 20]
        check(set.Max() == 20, "RemoveMax works");

        // RemovePredecessor
        set.RemovePredecessor(20); // Pred 20 is 10. -> [20]
        check(!set.Exists(10), "RemovePredecessor works");

        // RemoveSuccessor
        set.Insert(30); // [20, 30]
        set.RemoveSuccessor(20); // Succ 20 is 30. -> [20]
        check(!set.Exists(30), "RemoveSuccessor works");

        set.Clear();
        log(name + " tests passed.");
    }
}

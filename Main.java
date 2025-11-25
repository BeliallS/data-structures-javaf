import apsd.classes.containers.sequences.DynVector; // Check your package path!
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.iterators.ForwardIterator;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== MANUAL DEBUG: DynVector Logic Check ===");

        // 1. Create Instance
        // Note: If DynVector is abstract, change this to 'new DynLinearVector<>()' or whatever concrete class you use.
        DynVector<Long> vec = new DynVector<>();

        // 2. Populate [5, 3]
        System.out.println("Action: Inserting 5, then 3...");
        vec.InsertLast(5L);
        vec.InsertLast(3L);
        printState("Initial State", vec); // Expect Size 2

        // 3. Realloc (Grow Capacity)
        System.out.println("\nAction: Realloc(4)...");
        vec.Realloc(Natural.Of(4));
        printState("After Realloc", vec); // Expect Size 2 (Capacity 4)

        // 4. Trigger the Bug: ShiftRight
        // In a Dynamic Vector, this MUST increase the size.
        // We shift index 1 ('3') to the right by 2 spots.
        System.out.println("\nAction: ShiftRight(pos: 1, num: 2)...");
        vec.ShiftRight(Natural.ONE, Natural.Of(2));

        printState("After ShiftRight", vec);

        // 5. Verification
        long size = vec.Size().ToLong();

        if (size == 4) {
            // 2 items + 2 shift gap = 4 items
            System.out.println("\nSUCCESS: Size expanded correctly to " + size);
        } else if (size == 2) {
            System.out.println("\nFAILURE: Size remained static at " + size);
            System.out.println(" DIAGNOSIS: The 'size' variable was not updated.");
            System.out.println(" CHECK 1: Did you delete 'protected long size' in DynVector.java?");
            System.out.println(" CHECK 2: Does Expand() do 'this.size += ...'?");
        } else {
            System.out.println("\nRESULT: Size is " + size);
        }
    }

    // Helper to print content + size
    private static void printState(String label, DynVector<Long> v) {
        System.out.print(label + ": [ ");
        ForwardIterator<Long> it = v.FIterator();
        while (it.IsValid()) {
            Long val = it.GetCurrent();
            System.out.print((val == null ? "_" : val) + " ");
            it.Next();
        }
        System.out.println("] (Logical Size: " + v.Size().ToLong() + ")");
    }
}
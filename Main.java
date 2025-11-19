import apsd.classes.containers.collections.concretecollections.LLList;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.sequences.Sequence;

public class Main {

  static public void main(String[] args) {

      System.out.println("=== TEST SUBSEQUENCE EDGE CASES ===\n");

      // SETUP: Lista [10, 20, 30, 40, 50]
      // Indici:       0   1   2   3   4
      LLList<Integer> list = new LLList<>();
      list.InsertLast(10);
      list.InsertLast(20);
      list.InsertLast(30);
      list.InsertLast(40);
      list.InsertLast(50);

      System.out.print("Lista Base: ");
      PrintSeq(list); // [ 10 20 30 40 50 ]

      // ---------------------------------------------------------------
      // TEST 1: Singolo Elemento (Middle)
      // Caso: from == to. Verifica che il ciclo si fermi subito e inizializzi bene head/tail.
      // ---------------------------------------------------------------
      System.out.println("\n>> Test 1: Singolo Elemento (2, 2) -> Atteso: [ 30 ]");
      Check(list.SubSequence(Natural.Of(2), Natural.Of(2)), 1, 30, 30);

      // ---------------------------------------------------------------
      // TEST 2: Singolo Elemento (Last)
      // Caso: L'ultimo elemento. Verifica che non vada OutOfBound cercando il successivo.
      // ---------------------------------------------------------------
      System.out.println("\n>> Test 2: Ultimo Elemento (4, 4) -> Atteso: [ 50 ]");
      Check(list.SubSequence(Natural.Of(4), Natural.Of(4)), 1, 50, 50);

      // ---------------------------------------------------------------
      // TEST 3: Coda della lista (Tail Segment)
      // Caso: Da metà fino alla fine esatta.
      // ---------------------------------------------------------------
      System.out.println("\n>> Test 3: Segmento Finale (3, 4) -> Atteso: [ 40 50 ]");
      Check(list.SubSequence(Natural.Of(3), Natural.Of(4)), 2, 40, 50);

      // ---------------------------------------------------------------
      // TEST 4: Intera Lista (Full Copy)
      // Caso: Da 0 a Size-1.
      // ---------------------------------------------------------------
      System.out.println("\n>> Test 4: Full Copy (0, 4) -> Atteso: [ 10 20 30 40 50 ]");
      Check(list.SubSequence(Natural.Of(0), Natural.Of(4)), 5, 10, 50);

      // ---------------------------------------------------------------
      // TEST 5: Lista Vuota (Source Empty)
      // Caso: La lista originale è vuota. Qualsiasi SubSequence deve dare null.
      // ---------------------------------------------------------------
      System.out.println("\n>> Test 5: Lista Vuota -> Atteso: null");
      LLList<Integer> emptyList = new LLList<>();
      Sequence<Integer> resEmpty = emptyList.SubSequence(Natural.Of(0), Natural.Of(0));
      if (resEmpty == null) {
          System.out.println("✅ PASSATO (Restituito null su lista vuota)");
      } else {
          System.out.println("❌ FALLITO (Ha restituito qualcosa: " + resEmpty + ")");
      }

      // ---------------------------------------------------------------
      // TEST 6: Boundary Violation (Appena fuori)
      // Caso: to == Size. Deve dare null.
      // ---------------------------------------------------------------
      System.out.println("\n>> Test 6: Out of Bound (3, 5) su size 5 -> Atteso: null");
      Sequence<Integer> resOut = list.SubSequence(Natural.Of(3), Natural.Of(5));
      if (resOut == null) {
          System.out.println("✅ PASSATO");
      } else {
          System.out.println("❌ FALLITO (Non è null)");
      }
  }

    // --- HELPER FUNCTIONS ---

    // Controlla dimensione, primo e ultimo elemento
    public static void Check(Sequence<Integer> seq, long expectedSize, int first, int last) {
        if (seq == null) {
            System.out.println("❌ FALLITO: La sequenza è null!");
            return;
        }

        System.out.print("   Risultato: ");
        PrintSeq(seq);

        long realSize = seq.Size().ToLong();
        int realFirst = seq.GetFirst();
        int realLast = seq.GetLast();

        if (realSize != expectedSize) {
            System.out.println("❌ FALLITO Size: Atteso " + expectedSize + ", Trovato " + realSize);
            return;
        }
        if (realFirst != first) {
            System.out.println("❌ FALLITO First: Atteso " + first + ", Trovato " + realFirst);
            return;
        }
        if (realLast != last) {
            System.out.println("❌ FALLITO Last: Atteso " + last + ", Trovato " + realLast);
            return;
        }
        System.out.println("✅ PASSATO");
    }

    public static void PrintSeq(Sequence<Integer> seq) {
        if (seq == null) {
            System.out.println("null");
            return;
        }
        System.out.print("[ ");
        seq.TraverseForward(dat -> {
            System.out.print(dat + " ");
            return false;
        });
        System.out.println("]");
    }


  }




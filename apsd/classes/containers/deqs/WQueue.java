package apsd.classes.containers.deqs;

import apsd.classes.containers.collections.concretecollections.LLList;
import apsd.classes.containers.collections.concretecollections.VList;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.List;
import apsd.interfaces.containers.deqs.Queue;

/** Object: Wrapper queue implementation. */
public class WQueue<Data> implements Queue<Data> {

    protected final List<Data> lst;

    public WQueue() {
        // LLList è O(1) per InsertLast, GetFirst, e RemoveFirst.
        this.lst = new LLList<>();
    }

    public WQueue(List<Data> lst) {
        if (lst == null) {
            throw new NullPointerException("List cannot be null");
        }
        this.lst = lst;
    }

    public WQueue(TraversableContainer<Data> con) {
        this(); // Chiama WQueue() (crea this.lst = new LLList<>())
        if (con != null) {
            // Logica Coda (FIFO): (A, B, C) -> Enqueue(A), Enqueue(B), Enqueue(C)
            // La coda risultante è [A, B, C] (con A in testa).
            con.TraverseForward(dat -> {
                this.lst.InsertLast(dat); // Usiamo InsertLast per la logica Enqueue
                return false;
            });
        }
    }

    public WQueue(List<Data> lst, TraversableContainer<Data> con) {
        if (lst == null) {
            throw new NullPointerException("List cannot be null");
        }
        this.lst = lst; // Usa la lista fornita
        if (con != null) {
            // Popola la lista fornita usando la logica Coda (InsertLast)
            con.TraverseForward(dat -> {
                this.lst.InsertLast(dat);
                return false;
            });
        }
    }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

    @Override
    public Natural Size() {
        return lst.Size();
    }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

    @Override
    public void Clear() {
        lst.Clear();
    }

  /* ************************************************************************ */
  /* Override specific member functions from Queue                            */
  /* ************************************************************************ */

    @Override
    public Data Head() {
        if (IsEmpty()) { // Controlla PRIMA
            return null;
        }
        return lst.GetFirst();
    }

    /**
     * (BLU - Implementazione obbligatoria)
     * Mappa Dequeue() -> lst.RemoveFirst() (O(1) per LLList)
     * @throws java.util.NoSuchElementException se la coda è vuota
     */
    @Override
    public Data Dequeue() {
        return lst.FirstNRemove();
    }

    /**
     * (BLU - Implementazione obbligatoria)
     * Mappa Enqueue(dat) -> lst.InsertLast(dat) (O(1) per LLList)
     */
    @Override
    public void Enqueue(Data dat) {
        lst.InsertLast(dat);
    }

    /**
     * (BLU - Override Ottimizzato)
     * Sovrascrive l'implementazione 'default' (Head() + Dequeue())
     * e la mappa direttamente a lst.FirstNRemove() (O(1) per LLList).
     */
    @Override
    public Data HeadNDequeue() {
        return lst.FirstNRemove();
    }

}

package apsd.classes.containers.deqs;

import apsd.classes.containers.collections.concretecollections.LLList;
import apsd.classes.containers.collections.concretecollections.VList;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.List;
import apsd.interfaces.containers.deqs.Stack;

/** Object: Wrapper stack implementation. */
public class WStack<Data> implements Stack<Data>{

    protected final List<Data> lst;

    public WStack(){
        this.lst = new LLList<>();
    }

    public WStack(List<Data> lst) {
        if (lst == null) {
            throw new NullPointerException("List cannot be null");
        }
        this.lst = lst;
    }

    public WStack(TraversableContainer<Data> con) {
        this(); // Chiama WStack() (crea this.lst = new LLList<>())
        if (con != null) {
            // Per la logica Stack (LIFO), traversiamo in avanti (A, B, C)
            // e inseriamo in testa (InsertFirst).
            // Lo stack risultante sarà [C, B, A] (con C in cima).
            con.TraverseForward(dat -> {
                this.lst.InsertFirst(dat); // Usiamo InsertFirst per la logica Push
                return false;
            });
        }
    }

    public WStack(List<Data> lst, TraversableContainer<Data> con) {
        if (lst == null) {
            throw new NullPointerException("List cannot be null");
        }
        this.lst = lst; // Usa la lista fornita
        if (con != null) {
            // Popola la lista fornita usando la logica Stack (InsertFirst)
            con.TraverseForward(dat -> {
                this.lst.InsertFirst(dat);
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
  /* Override specific member functions from Stack                            */
  /* ************************************************************************ */

    @Override
    public Data Top() {
        if (IsEmpty()) {
            return null;
        }
        return lst.GetFirst();
    }

    /**
     * (BLU - Implementazione obbligatoria)
     * Mappa Pop() -> lst.RemoveFirst() (O(1) per LLList)
     * @throws java.util.NoSuchElementException se lo stack è vuoto (ereditato da RemoveFirst)
     */
    @Override
    public Data Pop() {
        return lst.FirstNRemove();
    }

    /**
     * (BLU - Implementazione obbligatoria)
     * Mappa Push(dat) -> lst.InsertFirst(dat) (O(1) per LLList)
     */
    @Override
    public void Push(Data dat) {
        lst.InsertFirst(dat);
    }

    /**
     * (BLU - Override Ottimizzato)
     * Sovrascrive l'implementazione 'default' (Top() + Pop())
     * e la mappa direttamente a lst.FirstNRemove() (O(1) per LLList).
     */
    @Override
    public Data TopNPop() {
        return lst.FirstNRemove();
    }

    /**
     * (BLU - Override Ottimizzato)
     * Sovrascrive l'implementazione 'default' (Pop() + Push()).
     * Deleghiamo ai nostri metodi locali (che sono O(1)).
     */
    @Override
    public void SwapTop(Data dat) {
        Pop();  // lst.RemoveFirst() O(1)
        Push(dat); // lst.InsertFirst(dat) O(1)
    }

    /**
     * (BLU - Override Ottimizzato)
     * Sovrascrive l'implementazione 'default' (Top() + Pop() + Push())
     * e la mappa direttamente a lst.GetNSetFirst(dat) (O(1) per LLList).
     */
    @Override
    public Data TopNSwap(Data dat) {

        return lst.GetNSetFirst(dat);
    }

}

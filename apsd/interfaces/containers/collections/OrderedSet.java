package apsd.interfaces.containers.collections;

import apsd.classes.utilities.Box;
import java.util.NoSuchElementException;

/**
 * Set con supporto a operazioni basate sull'ordinamento.
 */
public interface OrderedSet<Data extends Comparable<? super Data>> extends Set<Data> {


    default Data Min() throws NoSuchElementException {
        if (IsEmpty()) { // Controllo se e' vuoto
            throw new NoSuchElementException("OrderedSet is empty");
        }
        return FoldForward((dat, acc) -> {
            if (acc == null) {
                return dat;
            }

            return (dat.compareTo(acc) < 0) ? dat : acc;
        }, null);
    }

    default void RemoveMin() throws NoSuchElementException {
        Remove(Min()); // min restituisce i
    }


    default Data MinNRemove() throws NoSuchElementException {
        Data min = Min();
        Remove(min);
        return min;
    }

    default Data Max() throws NoSuchElementException {
        if (IsEmpty()) {
            throw new NoSuchElementException("OrderedSet is empty.");
        }
        return FoldForward((dat, acc) -> {
            if (acc == null) {
                return dat;
            }

            return (dat.compareTo(acc) > 0) ? dat : acc;
        }, null);
    }

    default void RemoveMax() throws NoSuchElementException {
        Remove(Max());
    }

    default Data MaxNRemove() throws NoSuchElementException {
        Data max = Max();
        Remove(max);
        return max;
    }

    default Data Predecessor(Data dat) {
        final Box<Data> pred = new Box<>(null);
        TraverseForward(elem -> {
            if (elem.compareTo(dat) < 0) { // È un candidato
                if (pred.Get() == null || elem.compareTo(pred.Get()) > 0) {
                    pred.Set(elem);
                }
            }
            return false; // Continua
        });
        return pred.Get();
    }

    default void RemovePredecessor(Data dat) {
        Data pred = Predecessor(dat);
        if (pred != null) {
            Remove(pred);
        }
    }

    default Data PredecessorNRemove(Data dat) {
        Data pred = Predecessor(dat);
        if (pred != null) {
            Remove(pred);
        }
        return pred;
    }

    default Data Successor(Data dat) {
        final Box<Data> succ = new Box<>(null);
        TraverseForward(elem -> {
            if (elem.compareTo(dat) > 0) {
                if (succ.Get() == null || elem.compareTo(succ.Get()) < 0) {
                    succ.Set(elem);
                }
            }
            return false;
        });
        return succ.Get();
    }

    default void RemoveSuccessor(Data dat) {
        Data succ = Successor(dat);
        if (succ != null) {
            Remove(succ);
        }
    }

    default Data SuccessorNRemove(Data dat) {
        Data succ = Successor(dat);
        if (succ != null) {
            Remove(succ);
        }
        return succ;
    }

}
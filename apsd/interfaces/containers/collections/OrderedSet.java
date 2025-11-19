package apsd.interfaces.containers.collections;

import apsd.classes.utilities.Box;
import java.util.NoSuchElementException;

/**
 * Set con supporto a operazioni basate sull'ordinamento.
 */
public interface OrderedSet<Data extends Comparable<? super Data>> extends Set<Data> {

    /**
     * Trova il minimo
     *
     * @return l'elemento minimo
     * @throws NoSuchElementException se il set è vuoto
     */
    default Data Min() throws NoSuchElementException {
        if (IsEmpty()) { // Controllo se e' vuoto
            throw new NoSuchElementException("OrderedSet is empty");
        }
        final Box<Data> min = new Box<>(null); // TF, Effectively final, etc
        TraverseForward(dat -> {
            // Confronta l'elemento corrente 'dat' con il minimo trovato finora
            if (min.Get() == null || dat.compareTo(min.Get()) < 0) {
                min.Set(dat); // Trovato un nuovo minimo
            }
            return false; // Continua (tf si interrompe in true)
        });
        return min.Get();
    }

    /**
     * Rimuove il minimo usando Min() e remove
     * @throws NoSuchElementException se il set è vuoto
     */
    default void RemoveMin() throws NoSuchElementException {
        Remove(Min()); // min restituisce i
    }

    /**
     * Rimuove il minimo e return del minimo
     *
     * @return l'elemento minimo che è stato rimosso
     * @throws NoSuchElementException se il set è vuoto
     */
    default Data MinNRemove() throws NoSuchElementException {
        Data min = Min();
        Remove(min);
        return min;
    }

    /**
     * Trova il massimo
     */
    default Data Max() throws NoSuchElementException {
        if (IsEmpty()) {
            throw new NoSuchElementException("OrderedSet is empty.");
        }
        final Box<Data> max = new Box<>(null);
        TraverseForward(dat -> {
            if (max.Get() == null || dat.compareTo(max.Get()) > 0) {
                max.Set(dat);
            }
            return false; // Continua
        });
        return max.Get();
    }

    /**
     * Rimuove il massimo
     */
    default void RemoveMax() throws NoSuchElementException {
        Remove(Max());
    }

    /**
     * Trova e rimuove il massimo
     */
    default Data MaxNRemove() throws NoSuchElementException {
        Data max = Max();
        Remove(max);
        return max;
    }

    /**
     * Trova il predecessore
     */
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

    /**
     * Rimuove il predecessore
     */
    default void RemovePredecessor(Data dat) {
        Data pred = Predecessor(dat);
        if (pred != null) {
            Remove(pred);
        }
    }

    /**
     * Trova e rimuove il predecessore
     */
    default Data PredecessorNRemove(Data dat) {
        Data pred = Predecessor(dat);
        if (pred != null) {
            Remove(pred);
        }
        return pred;
    }

    /**
     * Trova il successore
     */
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

    /**
     * Rimuove il successore
     */
    default void RemoveSuccessor(Data dat) {
        Data succ = Successor(dat);
        if (succ != null) {
            Remove(succ);
        }
    }

    /**
     * Trova e rimuove il successore (
     */
    default Data SuccessorNRemove(Data dat) {
        Data succ = Successor(dat);
        if (succ != null) {
            Remove(succ);
        }
        return succ;
    }

}
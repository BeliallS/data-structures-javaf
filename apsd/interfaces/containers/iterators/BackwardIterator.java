package apsd.interfaces.containers.iterators;

import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Predicate;

/** Interface: Iteratore all'indietro. */
public interface BackwardIterator<Data> extends Iterator<Data> {

    /**
     * Sposta l'iteratore all'elemento precedente.
     * @throws java.util.NoSuchElementException se l'iteratore non è valido (IsValid() == false).
     */
    default void Prev() {
        DataNPrev();
    }

    /**
     * Sposta l'iteratore all'indietro di 'n' posizioni.
     * @param n il numero di passi da fare all'indietro.
     */
    default void Prev(Natural n) {
        if (n == null) {
            throw new NullPointerException("Natural non può essere null.");
        }
        for (long i = 0; i < n.ToLong() && IsValid(); ++i) {
            Prev();
        }
    }

    /**
     * Restituisce l'elemento corrente e sposta l'iteratore all'indietro.
     * @return l'elemento che era corrente prima dello spostamento.
     * @throws java.util.NoSuchElementException se l'iteratore non è valido (IsValid() == false).
     */
    Data DataNPrev() throws java.util.NoSuchElementException;

    /**
     * Esegue un'azione per ogni elemento rimanente, finché l'azione non restituisce 'true'.
     * @param fun il predicato da applicare.
     * @return 'true' se l'attraversamento è stato interrotto, 'false' altrimenti.
     */
    default boolean ForEachBackward(Predicate<Data> fun) {
        if (fun != null) {
            while (IsValid()) {
                if (fun.Apply(DataNPrev())) {
                    return true;
                }
            }
        }
        return false;
    }

}

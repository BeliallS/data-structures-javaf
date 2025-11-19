package apsd.interfaces.containers.base;

import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.traits.Predicate;

/** Interface: TraversableContainer con supporto all'iterazione. */
public interface IterableContainer<Data> extends TraversableContainer<Data>{

    /**
     * @return un iteratore per l'attraversamento in avanti
     */
    ForwardIterator<Data> FIterator();

    /**
     * @return un iteratore per l'attraversamento all'indietro
     */
    BackwardIterator<Data> BIterator();

    /**
     * Confronta questo contenitore con un altro per l'uguaglianza
     * @param other il contenitore con cui confrontare
     * @return true se i contenitori hanno la stessa dimensione e gli stessi elementi
     * nello stesso ordine, false altrimenti
     */
    default boolean IsEqual(IterableContainer<Data> other) {
        if (other == null) { // Null check
            return false;
        }

        if (!this.Size().equals(other.Size())) { // Same size check
            return false;
        }

        // Iterazione su entrambi contenitori in contemporanea
        ForwardIterator<Data> thisIter = this.FIterator();
        ForwardIterator<Data> otherIter = other.FIterator();

        // Iterazione finche' thisIter ha elementi
        while (thisIter.IsValid()) {
            // Dati da entrambi
            Data d1 = thisIter.DataNNext();
            Data d2 = otherIter.DataNNext();

            // Controllo null-safe (entrambi null)
            if (!(d1 == null ? d2 == null : d1.equals(d2))) {
                return false; // Mismatch
            }
        }
        return true; // Tutti gli elementi corrispondono
    }


    /* ************************************************************************ */
  /* Override specific member functions from TraversableContainer             */
  /* ************************************************************************ */

    /**
     * Implementa l'attraversamento in avanti usando il nuovo metodo {@link #FIterator()}.
     * @param fun La funzione da applicare a ogni elemento
     * @return true se l'attraversamento è stato interrotto (il predicato ha restituito true), false altrimenti.
     */
    @Override
    default boolean TraverseForward(Predicate<Data> fun) {
        if (fun == null) { // Null check
            return false;
        }

        ForwardIterator<Data> iter = FIterator();

        //Iter finche ci sono elementi
        while (iter.IsValid()) {
            if (fun.Apply(iter.DataNNext())) { // Applica la funzione al dato, e avanza l'iteratore
                return true; // Attraversamento interrotto
            }
        }
        return false; // Attraversamento completato
    }

    /**
     * Implementa l'attraversamento all'indietro usando il nuovo metodo {@link #BIterator()}.
     * @param fun La funzione da applicare a ogni elemento
     * @return true se l'attraversamento è stato interrotto (il predicato ha restituito true), false altrimenti.
     */
    @Override
    default boolean TraverseBackward(Predicate<Data> fun) {
        if (fun == null) { // Null  check
            return false;
        }

        BackwardIterator<Data> iter = BIterator();

        // Iter finche ci sono elementi
        while (iter.IsValid()) {
            if (fun.Apply(iter.DataNPrev())) { // Applica la funzione al dato, e avanza l'iteratore
                return true; // Attraversamento interrotto
            }
        }
        return false; // Attraversamento completato
    }


}

package apsd.interfaces.containers.base;

import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.traits.Predicate;

/** Interface: TraversableContainer con supporto all'iterazione. */
public interface IterableContainer<Data> extends TraversableContainer<Data>{

    /**
     * @return un iteratore per l'attraversamento in avanti.
     */
    ForwardIterator<Data> FIterator();

    /**
     * @return un iteratore per l'attraversamento all'indietro.
     */
    BackwardIterator<Data> BIterator();

    /**
     * Confronta questo contenitore con un altro per l'uguaglianza.
     * @param other il contenitore con cui confrontare.
     * @return true se i contenitori hanno la stessa dimensione e gli stessi elementi
     * nello stesso ordine, false altrimenti.
     */
    default boolean IsEqual(IterableContainer<Data> other) {
        if (other == null) {
            return false;
        }

        if (!this.Size().equals(other.Size())) {
            return false;
        }

        ForwardIterator<Data> thisIter = this.FIterator();
        ForwardIterator<Data> otherIter = other.FIterator();

        while (thisIter.IsValid()) {
            Data d1 = thisIter.DataNNext();
            Data d2 = otherIter.DataNNext();

            // Controllo null-safe
            if (!(d1 == null ? d2 == null : d1.equals(d2))) {
                return false;
            }
        }
        return true;
    }


    /* ************************************************************************ */
  /* Override specific member functions from TraversableContainer             */
  /* ************************************************************************ */

    /**
     * Implementa TraverseForward() usando il nuovo metodo NERO (FIterator).
     */
    @Override
    default boolean TraverseForward(Predicate<Data> fun) {
        if (fun == null) {
            return false;
        }

        ForwardIterator<Data> iter = FIterator();
        while (iter.IsValid()) {
            if (fun.Apply(iter.DataNNext())) {
                return true; // Attraversamento interrotto
            }
        }
        return false; // Attraversamento completato
    }

    /**
     * (BLU -> trasformato in VERDE/default)
     * Implementa TraverseBackward() usando il nuovo metodo NERO (BIterator).
     */
    @Override
    default boolean TraverseBackward(Predicate<Data> fun) {
        if (fun == null) {
            return false;
        }

        BackwardIterator<Data> iter = BIterator();
        while (iter.IsValid()) {
            // Usiamo DataNPrev() che ottiene il dato corrente E sposta l'iteratore
            if (fun.Apply(iter.DataNPrev())) {
                return true; // Attraversamento interrotto
            }
        }
        return false; // Attraversamento completato
    }


}

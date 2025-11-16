package apsd.interfaces.containers.collections;

import apsd.interfaces.containers.base.IterableContainer;

public interface Set<Data> extends Collection<Data> {


    /**
     * Esegue l'operazione di Unione.
     * Aggiunge tutti gli elementi di 'otherSet' a 'this' set.
     * @param otherSet l'altro insieme da unire.
     */
    default void Union(Set<Data> otherSet){
        otherSet.TraverseForward(dat -> {
            this.Insert(dat);
            return false;
        });
    }

    /**
     * Esegue l'operazione di Differenza
     * Rimuove da 'this' set tutti gli elementi presenti in 'otherSet'.
     * @param otherSet l'altro insieme.
     */
    default void Difference(Set<Data> otherSet){
        otherSet.TraverseForward(dat -> {
           this.Remove(dat);
           return false;
        });
    }

    /**
     * Esegue l'operazione di Intersezione
     * Mantiene in 'this' set solo gli elementi presenti anche in 'otherSet'
     * @param otherSet l'altro insieme.
     */
    default void Intersection(Set<Data> otherSet){
        this.Filter(otherSet::Exists);
    }

  /* ************************************************************************ */
  /* Override specific member functions from IterableContainer                */
  /* ************************************************************************ */

    @Override
    default boolean IsEqual(IterableContainer<Data> other) {
        if (other == null) {
            return false;
        }
        if (this == other) {
            return true;
        }

        // Le dimensioni devono essere uguali
        if (!this.Size().equals(other.Size())) {
            return false;
        }

        //'this' deve contenere tutti gli elementi di 'other'.
        // 'other' è un IterableContainer, quindi ha TraverseForward (da TraversableC)
        // 'this' è un Set, quindi ha Exists (da Collection -> TraversableC)

        // TraverseForward ritorna 'true' se interrotto.
        // Vogliamo interrompere se troviamo un elemento in 'other'
        // che NON è in 'this'.
        boolean mismatchFound = other.TraverseForward(dat -> {
            if (!this.Exists(dat)) {
                return true; // Trovato un mismatch -> Interrompi
            }
            return false; // Elemento OK -> Continua
        });

        // Se l'attraversamento è stato interrotto (mismatchFound == true),
        // i set non sono uguali.
        return !mismatchFound;
    }

}

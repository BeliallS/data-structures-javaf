package apsd.interfaces.containers.collections;

import apsd.interfaces.containers.base.IterableContainer;

public interface Set<Data> extends Collection<Data> {

    default void Union(Set<Data> otherSet){
        otherSet.TraverseForward(dat -> {
            this.Insert(dat);
            return false;
        });
    }

    default void Difference(Set<Data> otherSet){
        otherSet.TraverseForward(dat -> {
           this.Remove(dat);
           return false;
        });
    }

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

        boolean mismatchFound = other.TraverseForward(dat -> {
            if (!this.Exists(dat)) {
                return true; // Trovato un mismatch -> Interrompi
            }
            return false; // Elemento OK -> Continua
        });

        // Se l'attraversamento è stato interrotto (mismatchFound == true) i set non sono uguali
        return !mismatchFound;
    }

}

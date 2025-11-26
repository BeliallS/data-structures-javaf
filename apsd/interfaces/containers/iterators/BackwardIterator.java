package apsd.interfaces.containers.iterators;

import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Predicate;

/** Interface: Iteratore all'indietro. */
public interface BackwardIterator<Data> extends Iterator<Data> {

    default void Prev() {
        DataNPrev();
    }

    default void Prev(Natural n) {
        if (n == null) {
            throw new NullPointerException("Natural non può essere null");
        }
        for (long i = 0; i < n.ToLong() && IsValid(); ++i) {
            Prev();
        }
    }

    Data DataNPrev() throws java.util.NoSuchElementException;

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

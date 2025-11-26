package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.SortedIterableContainer;

/** Interface: Sequence & SortedIterableContainer. */
public interface SortedSequence<Data extends Comparable<? super Data>> extends Sequence<Data>, SortedIterableContainer<Data>{

  /* ************************************************************************ */
  /* Override specific member functions from MembershipContainer              */
  /* ************************************************************************ */


    @Override
    default boolean Exists(Data dat) {
        // Usiamo un Box per memorizzare il risultato
        final Box<Boolean> found = new Box<>(false);

        TraverseForward(elem -> {
            int cmp;
            if (elem == null || dat == null) {
                if (elem == dat) { // Trovato (null == null)
                    found.Set(true);
                    return true; // Interrompi
                }
                cmp = (elem == null) ? -1 : 1;
            } else {
                cmp = elem.compareTo(dat);
            }

            if (cmp == 0) {
                found.Set(true);
                return true; // Trovato, interrompi
            }

            if (cmp > 0) {
                return true; // Elem > dat. Interrompi (non trovato)
            }

            return false; // Continua (elem < dat)
        });

        return found.Get();
    }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

    @Override
    default Natural Search(Data dat) {
        final Box<Natural> idx = new Box<>(Natural.ZERO);
        final Box<Boolean> found = new Box<>(false);

        TraverseForward(elem -> {
            int cmp;
            if (elem == null || dat == null) {
                if (elem == dat) {
                    found.Set(true);
                    return true; // Trovato (null == null), interrompi
                }
                cmp = (elem == null) ? -1 : 1;
            } else {
                cmp = elem.compareTo(dat);
            }

            if (cmp == 0) {
                found.Set(true);
                return true; // Trovato, interrompi
            }

            if (cmp > 0) {
                return true; // Elem > dat. Interrompi (non trovato)
            }

            idx.Set(idx.Get().Increment());
            return false; // Continua (elem < dat)
        });

        if (found.Get()) {
            return idx.Get();
        } else {
            return Size(); // Non trovato
        }
    }

}

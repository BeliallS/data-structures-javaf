package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.SortedIterableContainer;

/** Interface: Sequence & SortedIterableContainer. */
public interface SortedSequence<Data extends Comparable<? super Data>> extends Sequence<Data>, SortedIterableContainer<Data>{

  /* ************************************************************************ */
  /* Override specific member functions from MembershipContainer              */
  /* ************************************************************************ */

    /**
     * Specializza Exists() per una sequenza ordinata.
     * L'attraversamento si ferma presto se si incontra un elemento > dat.
     */
    @Override
    default boolean Exists(Data dat) {
        // Usiamo un Box per memorizzare il risultato, perché TraverseForward
        // usa il 'true' di ritorno per 'interrotto', non per 'trovato'.
        final Box<Boolean> found = new Box<>(false);

        // TraverseForward è ereditato e implementato in IterableContainer
        TraverseForward(elem -> {
            // Gestione comparazione (simile a quella in TraversableContainer)
            int cmp;
            if (elem == null || dat == null) {
                if (elem == dat) { // Trovato (null == null)
                    found.Set(true);
                    return true; // Interrompi
                }
                // Definiamo un ordinamento: null è < di qualsiasi altra cosa
                cmp = (elem == null) ? -1 : 1;
            } else {
                cmp = elem.compareTo(dat);
            }

            if (cmp == 0) {
                found.Set(true);
                return true; // Trovato, interrompi
            }

            if (cmp > 0) {
                return true; // **Ottimizzazione**: Elem > dat. Interrompi (non trovato)
            }

            return false; // Continua (elem < dat)
        });

        return found.Get();
    }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

    /**
     * (BLU - Override di un metodo VERDE/default)
     * Specializza Search() per una sequenza ordinata.
     * (RIPRISTINATO - usa Box<Natural>)
     */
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
                return true; // **Ottimizzazione**: Elem > dat. Interrompi (non trovato)
            }

            idx.Set(idx.Get().Increment());
            return false; // Continua (elem < dat)
        });

        if (found.Get()) {
            return idx.Get(); // MODIFICATO: Usa .Get()
        } else {
            return Size(); // Non trovato
        }
    }

}

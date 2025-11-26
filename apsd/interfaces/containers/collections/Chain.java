package apsd.interfaces.containers.collections;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.sequences.RemovableAtSequence;

import java.util.Objects;

public interface Chain<Data> extends Set<Data>, RemovableAtSequence<Data> {


    default boolean InsertIfAbsent(Data element){
        if (Exists(element)) { // Controllo se esiste
            return false;
        } else {
            return Insert(element); // Se non esiste -> Insert
        }
    }

    default void RemoveOccurrences(Data element) {
        while (Remove(element)) { // Remove returns true se elimina qualcosa, false altrimenti
            // continua a rimuovere
        }
    }

    default Chain<Data> SubChain(Natural from, Natural to) {
        return (Chain<Data>) SubSequence(from, to);
    }

    /* **************************************************/
    /* Override specific member functions from Sequence */
    /* ************************************************ */

    @Override
    default Natural Search(Data dat) {
        final Natural idx = new Natural(0L); // contatore indice

        boolean found = TraverseForward(elem -> { // TF
            if (Objects.equals(elem, dat)) { // Confronto
                return true; // Trovato
            }
            idx.Increment(); // indice increment
            return false; // continua
        });

        if (found) {
            return idx; // Se lo trova return indice
        } else {
            return Size(); // Se no
        }
    }
}

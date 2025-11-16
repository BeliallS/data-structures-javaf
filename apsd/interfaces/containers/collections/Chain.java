package apsd.interfaces.containers.collections;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.sequences.RemovableAtSequence;

import java.util.Objects;

public interface Chain<Data> extends Set<Data>, RemovableAtSequence<Data> {

    /**
     * (VERDE - Concreto/default)
     * Inserisce un elemento solo se non è già presente.
     * Si basa su Exists(dat) (VERDE, ereditato) e Insert(dat) (NERO, ereditato).
     * @param element l'elemento da inserire.
     * @return true se l'elemento è stato inserito, false se era già presente.
     */
    default boolean InsertIfAbsent(Data element){
        // Exists(dat) è VERDE (O(N)), ereditato da Set -> TraversableContainer
        if (Exists(element)) {
            return false;
        } else {
            // Insert(dat) è NERO (astratto), ereditato da Set.
            // La classe concreta lo implementerà (probabilmente come InsertLast).
            // Diamo per scontato che l'inserimento abbia successo.
            return Insert(element);
        }
    }

    /**
     * (VERDE - Concreto/default)
     * Rimuove tutte le occorrenze di un elemento.
     * (Dato che è un Set, ci aspettiamo al massimo 1 occorrenza,
     * ma il loop while è sicuro).
     * @param element l'elemento da rimuovere.
     */
    default void RemoveOccurrences(Data element) {
        // Remove(dat) è NERO (astratto), ereditato da Set.
        // Il loop gestisce la rimozione di occorrenze multiple (sebbene
        // un Set non dovrebbe averle).
        while (Remove(element)) {
            // continua a rimuovere
        }
    }

    /**
     * (VERDE - Concreto/default)
     * Metodo di comodo. Delega al metodo NERO 'SubSequence' (ereditato)
     * e fa un cast, fidandosi che la classe concreta
     * restituisca una Chain.
     */
    default Chain<Data> SubChain(Natural from, Natural to) {
        // SubSequence(from, to) è NERO (astratto), ereditato da RemovableAtSequence
        return (Chain<Data>) SubSequence(from, to);
    }


    /* **************************************************/
    /* Override specific member functions from Sequence */
    /* ************************************************ */

    /**
     * Sovrascrive il metodo 'Search(dat)' ereditato da Sequence
     */
    // Questo è quello che stai proponendo di mettere in Chain.java
    @Override
    default Natural Search(Data dat) {
        final Natural idx = new Natural(0L);
        boolean found = TraverseForward(elem -> { // Ereditato da IterableContainer
            if (Objects.equals(elem, dat)) {
                return true; // Trovato
            }
            idx.Increment(); // Efficiente
            return false;
        });

        if (found) {
            return idx;
        } else {
            return Size(); // Ereditato da Container
        }
    }
}

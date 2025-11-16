package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.IterableContainer;
import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;

import java.util.Objects;

/** Interface: IterableContainer con supporto alla lettura e ricerca tramite posizione. */
public interface Sequence<Data> extends IterableContainer<Data>{

    /**
     * Restituisce l'elemento alla posizione specificata
     * @param position l'indice dell'elemento da restituire
     * @return l'elemento alla posizione data
     */
    default Data GetAt(Natural position) throws IndexOutOfBoundsException {
        ExcIfOutOfBound(position);
        ForwardIterator<Data> iter = FIterator();
        iter.Reset();
        iter.Next(position);
        return iter.GetCurrent();
    }

    /**
     * Restituisce il primo elemento della sequenza
     * @return il primo elemento
     */
    default Data GetFirst() throws IndexOutOfBoundsException{
        if(IsEmpty()) throw new IndexOutOfBoundsException("Sequenza empty");
        return GetAt(Natural.ZERO);
    }

    /**
     * Restituisce l'ultimo elemento della sequenza
     * @return l'ultimo elemento
     */
    default Data GetLast() throws IndexOutOfBoundsException{
        if (IsEmpty()) {
            throw new IndexOutOfBoundsException("Cannot GetLast from an empty sequence.");
        }
        Natural lastIndex = Size().Decrement();
        return GetAt(lastIndex);
    }

    /**
     * Cerca un elemento nella sequenza
     * @param dat l'elemento da cercare
     * @return un Natural che rappresenta l'indice della prima occorrenza,
     * o un valore >= Size() se non trovato
     */
    default Natural Search(Data dat) {
        Box<Natural> idx = new Box<>(Natural.ZERO);

        boolean found = TraverseForward(elem -> {
            if (Objects.equals(elem, dat)) {
                return true;
            }
            idx.Set(idx.Get().Increment());
            return false;
        });

        if (found) {
            return idx.Get();
        } else {
            return Size();
        }
    }

    /**
     * Verifica se una data posizione e' un indice valido
     * @param position l'indice da verificare
     * @return true se position < Size(), false altrimenti
     */
    default boolean IsInBound(Natural position){
        if(position == null){
            return false;
        }
        return (position.ToLong() < Size().ToLong());
    }

    /**
     * Controlla se l'indice è valido e lancia un'eccezione se non lo è
     * @param num l'indice da controllare
     * @return il valore long dell'indice, se valido
     * @throws NullPointerException se num è null
     * @throws IndexOutOfBoundsException se l'indice è >= Size()
     */
    default long ExcIfOutOfBound(Natural num) throws IndexOutOfBoundsException {
        if (num == null) throw new NullPointerException("Natural number cannot be null!");
        long idx = num.ToLong();
        long size = Size().ToLong(); // Size() è BLU/VERDE ereditato
        if (idx >= size) throw new IndexOutOfBoundsException("Index out of bounds: " + idx + "; Size: " + size + "!");
        return idx;
    }

    /**
     * Genera una sotto sequenza dati due indici
     * @param from da quale numero Natural
     * @param to fino a quale numero Natural
     * @return una nuova sequenza dato i parametri
     */
    Sequence<Data> SubSequence(Natural from, Natural to);

}
package apsd.interfaces.containers.collections;

import apsd.classes.utilities.Box;
import apsd.classes.utilities.MutableNatural;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.sequences.SortedSequence;
import java.util.Objects;

import apsd.interfaces.containers.iterators.ForwardIterator;

import java.util.NoSuchElementException;


public interface SortedChain<Data extends Comparable<? super Data>> extends OrderedChain<Data>, SortedSequence<Data> {

    default Natural SearchPredecessor(Data dat) {
        // Box per l'indice migliore (inizia vuoto)
        Natural Data = null;
        final Box<Natural> bestIdx = new Box<>(Data);
        // Box per il contatore (inizia a 0)
        final Box<Natural> currentIdx = new Box<>(Natural.ZERO);

        TraverseForward(elem -> {
            // Gestione null/confronto
            int cmp;
            if (Objects.equals(elem, dat)) {
                return true; // Trovato, fermati (il predecessore è 'bestIdx')
            }
            if (elem == null || dat == null) {
                cmp = (elem == null) ? -1 : 1;
            } else {
                cmp = elem.compareTo(dat);
            }

            // Logica
            if (cmp < 0) {
                // elem < dat. Questo è un potenziale predecessore.
                bestIdx.Set(currentIdx.Get()); // Salva l'indice corrente

                currentIdx.Set(currentIdx.Get().Increment());
                return false; // Continua
            } else {
                // elem >= dat. Superato il punto
                return true; // Interrompi
            }
        });

        // Restituisci il risultato
        Natural result = bestIdx.Get();
        return (result != null) ? result : Size(); // Restituisce Size() se non trovato
    }

    default Natural SearchSuccessor(Data dat) {
        final MutableNatural idx = new MutableNatural(0L);

        // Usiamo TraverseForward che si interrompe al 'true'
        boolean found = TraverseForward(elem -> {
            if (Objects.equals(elem, dat)) {
                idx.Increment();
                return false; // Trovato 'dat', continua a cercare il successore
            }
            if (dat == null && elem != null) { // elem > dat (null)
                return true; // Trovato successore, interrompi
            }
            if (elem == null) { // elem < dat (non-null)
                idx.Increment();
                return false; // Continua
            }

            int cmp = elem.compareTo(dat);
            if (cmp > 0) {
                return true; // Trovato il primo successore
            }
            idx.Increment();
            return false; // Continua (elem <= dat)
        });

        // Se 'found' è true, l'attraversamento è stato interrotto e 'idx' contiene l'indice del successore
        return found ? idx.ToNatural() : Size();
    }


    /* ************************************************************************ */
    /* Override specific member functions from Set                              */
    /* ************************************************************************ */

    default void Intersection(SortedChain<Data> chn) {
        Natural i = Natural.ZERO;
        Natural j = Natural.ZERO;

        // Loop finché 'i' è valido (Size() si riduce)
        while (i.compareTo(Size()) < 0 && j.compareTo(chn.Size()) < 0) {
            int cmp = GetAt(i).compareTo(chn.GetAt(j));

            if (cmp < 0) {
                RemoveAt(i);
            } else if (cmp > 0) {
                j = j.Increment();
            } else {
                i = i.Increment();
                j = j.Increment();
            }
        }

        while (i.compareTo(Size()) < 0) {
            RemoveAt(i);
        }
    }

    /* ************************************************************************ */
    /* Override specific member functions from Sequence                         */
    /* ************************************************************************ */

    @Override
    default Natural Search(Data dat) {
        return SortedSequence.super.Search(dat);
    }

    /* ************************************************************************ */
    /* Override specific member functions from OrderedSet                       */
    /* ************************************************************************ */

    @Override
    default Data Min() throws NoSuchElementException {
        if (IsEmpty()) {
            return null;
        }
        return GetFirst();
    }

    @Override
    default Data MinNRemove() throws NoSuchElementException {
        if (IsEmpty()) {
            throw new NoSuchElementException("Cannot call MinNRemove() on an empty SortedChain.");
        }
        return FirstNRemove();
    }

    @Override
    default void RemoveMin() throws NoSuchElementException {
        if (IsEmpty()) {
            throw new NoSuchElementException("Cannot call RemoveMin() on an empty SortedChain.");
        }
        RemoveFirst();
    }

    @Override
    default Data Max() throws NoSuchElementException {
        if (IsEmpty()) {
            return null;
        }
        return GetLast();
    }

    @Override
    default Data MaxNRemove() throws NoSuchElementException {
        if (IsEmpty()) {
            throw new NoSuchElementException("Cannot call MaxNRemove() on an empty SortedChain.");
        }
        return LastNRemove();
    }

    @Override
    default void RemoveMax() throws NoSuchElementException {
        if (IsEmpty()) {
            throw new NoSuchElementException("Cannot call RemoveMax() on an empty SortedChain.");
        }
        RemoveLast();
    }

    @Override
    default Data Predecessor(Data dat) {
        Natural idx = SearchPredecessor(dat);
        if (idx.compareTo(Size()) < 0) {
            return GetAt(idx);
        }
        return null;
    }

    @Override
    default Data PredecessorNRemove(Data dat) {
        Natural idx = SearchPredecessor(dat);
        if (idx.compareTo(Size()) < 0) {
            return AtNRemove(idx);
        }
        return null;
    }

    @Override
    default void RemovePredecessor(Data dat) {
        Natural idx = SearchPredecessor(dat);
        if (idx.compareTo(Size()) < 0) {
            RemoveAt(idx);
        }
    }

    @Override
    default Data Successor(Data dat) {
        Natural idx = SearchSuccessor(dat);
        if (idx.compareTo(Size()) < 0) {
            return GetAt(idx);
        }
        return null;
    }

    @Override
    default Data SuccessorNRemove(Data dat) {
        Natural idx = SearchSuccessor(dat);
        if (idx.compareTo(Size()) < 0) {
            return AtNRemove(idx);
        }
        return null;
    }

    @Override
    default void RemoveSuccessor(Data dat) {
        Natural idx = SearchSuccessor(dat);
        if (idx.compareTo(Size()) < 0) {
            RemoveAt(idx);
        }
    }

}
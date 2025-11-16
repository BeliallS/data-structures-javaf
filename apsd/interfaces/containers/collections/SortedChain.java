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

                // *** CORRETTO: Usa la logica 'Box' e 'Natural' (immutabile) ***
                currentIdx.Set(currentIdx.Get().Increment());
                return false; // Continua
            } else {
                // elem >= dat. Superato il punto.
                return true; // Interrompi
            }
        });

        // Restituisci il risultato
        Natural result = bestIdx.Get();
        return (result != null) ? result : Size(); // Restituisce Size() se non trovato
    }

    /**
     * Trova l'indice del successore (l'elemento più piccolo > dat).
     */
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
                return true; // Trovato il primo successore. Stop.
            }
            idx.Increment();
            return false; // Continua (elem <= dat)
        });

        // Se 'found' è true, l'attraversamento è stato interrotto
        // e 'idx' contiene l'indice del successore.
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
            // GetAt(i) è O(N) per LL, O(1) per V
            // chn.GetAt(j) è O(N) o O(1)
            int cmp = GetAt(i).compareTo(chn.GetAt(j));

            if (cmp < 0) {
                // Elemento in 'this' è < di quello in 'chn'.
                // Non può essere nell'intersezione. Rimuovi.
                RemoveAt(i); // O(N) per LL, O(N) per V
                // *** CORREZIONE LOGICA: Non incrementare 'i' ***
                // RemoveAt(i) sposta l'elemento (i+1) in posizione (i).
            } else if (cmp > 0) {
                // Elemento in 'chn' è più piccolo. Avanza 'j'.
                j = j.Increment();
            } else {
                // cmp == 0. Elemento è in entrambi. Tienilo.
                // Avanza entrambi gli indici.
                i = i.Increment();
                j = j.Increment();
            }
        }
        // Pulisci la coda
        // Se 'j' ha raggiunto la fine, tutti gli elementi rimanenti
        // in 'this' (da 'i' in poi) non sono in 'chn' e vanno rimossi.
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

    /**
     * Sovrascrive l'implementazione VERDE (O(N) lenta) di OrderedSet.
     * Usiamo GetFirst() (VERDE, O(N)) che è più efficiente
     * perché ora (grazie a SortedSequence) sappiamo che l'iteratore è ordinato.
     */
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

    /**
     * (BLU -> VERDE)
     * Sovrascrive l'implementazione VERDE (O(N) lenta) di OrderedSet.
     * Usiamo GetLast() (VERDE, O(N))
     */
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

    /**
     * Sovrascrive l'implementazione VERDE (O(N) lenta) di OrderedSet.
     * Deleghiamo al nostro nuovo metodo VERDE (SearchPredecessor)
     * e a GetAt (VERDE, O(N)).
     */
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

    /**
     * (BLU -> VERDE)
     * Sovrascrive l'implementazione VERDE (O(N) lenta) di OrderedSet.
     * Deleghiamo al nostro nuovo metodo VERDE (SearchSuccessor)
     * e a GetAt (VERDE, O(N)).
     */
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
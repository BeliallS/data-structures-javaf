package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ReallocableContainer;

public interface Vector<Data> extends ReallocableContainer, MutableSequence<Data> {

    /**
     * Sposta un blocco di elementi a sinistra di {@code num} posizioni,
     * partendo dalla posizione {@code pos}
     * @param pos la posizione di destinazione
     * @param num il numero di posizioni di cui spostare
     */
    default void ShiftLeft(Natural pos, Natural num) {
        long startPos = ExcIfOutOfBound(pos);
        long shift = num.ToLong();
        if (shift <= 0) return;

        long size = Size().ToLong();
        long writer = startPos;
        long reader = startPos + shift;

        // 1. Copia gli elementi
        while (reader < size) {
            SetAt(GetAt(Natural.Of(reader)), Natural.Of(writer));
            reader++;
            writer++;
        }

        // 2. Nulla gli elementi rimanenti alla fine
        while (writer < size) {
            SetAt(null, Natural.Of(writer));
            writer++;
        }
    }

    /**
     * Sposta l'intero vettore a sinistra di {@code num} posizioni
     * @param num posizioni da spostare
     */
    default void ShiftLeft(Natural num){
        ShiftLeft(Natural.ZERO, num);
    }

    /**
     * Sposta l'intero vettore a sinistra di 1 posizione (il primo)
     */
    default void ShiftFirstLeft(){
        ShiftLeft(Natural.ONE);
    }

    /**
     * Sposta l'intero vettore a sinistra di {@code Size() - 1} posizioni
     * Rimane solo l'ultimo elemento (nella posizione 0)
     */
    default void ShiftLastLeft(){
        if (IsEmpty()) return;
        ShiftLeft(Size().Decrement(), Natural.ONE);
    }

    /**
     * Sposta tutti gli elementi da {@code pos} fino alla fine
     * a destra di {@code num} posizioni
     * @param pos la posizione di partenza (base 0)
     * @param num il numero di posizioni di cui spostare
     */
    default void ShiftRight(Natural pos, Natural num) throws IndexOutOfBoundsException {
        long startPos = ExcIfOutOfBound(pos);
        long shift = num.ToLong();
        if (shift <= 0) return;

        long size = Size().ToLong();


        long elementsToMove = size - startPos;
        if (shift > elementsToMove) {
            shift = elementsToMove;
        }
        if (startPos + shift > size) {
            shift = size - startPos;
        }

        long reader = size - 1 - shift;
        long writer = size - 1;

        // 1. Copia
        while (reader >= startPos) {
            SetAt(GetAt(Natural.Of(reader)), Natural.Of(writer));
            reader--;
            writer--;
        }

        // 2. Nulla le posizioni all'inizio
        writer = startPos;
        long count = 0;
        while (writer < size && count < shift) {
            SetAt(null, Natural.Of(writer));
            writer++;
            count++;
        }
    }

    /**
     * Sposta l'intero vettore a destra di {@code num} posizioni
     * @param num posizioni da spostare
     */
    default void ShiftRight(Natural num){
        ShiftRight(Natural.ZERO, num);
    }

    /**
     * Sposta l'intero vettore a destra di 1 posizione
     */
    default void ShiftFirstRight(){
        ShiftRight(Natural.ONE);
    }

    /**
     * Sposta l'intero vettore a destra di {@code Size()-1 } posizioni
     */
    default void ShiftLastRight(){
        if (IsEmpty()) return;
        ShiftRight(Size().Decrement(), Natural.ONE);
    }


    default Vector<Data> SubVector(Natural from, Natural to) {
        return (Vector<Data>) SubSequence(from, to);
    }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

    @Override
    default Natural Size(){
        return Capacity();
    }


}

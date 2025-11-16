package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.sequences.DynVector;

/** Object: Abstract dynamic circular vector base implementation. */
abstract public class DynCircularVectorBase<Data> extends CircularVectorBase<Data> implements DynVector<Data>{

    protected long size = 0L;

    public DynCircularVectorBase() {
        super();
        this.size = 0L;
    }

    public DynCircularVectorBase(Natural inisize) {
        super(inisize);
        this.size = 0L;
    }


    /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

    @Override
    public Natural Size() {
        return Natural.Of(this.size);
    }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

    @Override
    public void Clear() {
        this.size = 0L;
        this.start = 0L;
        // Chiama super.Clear() (da VectorBase) per fare il null-out
        // dell'array e liberare i riferimenti per il GC.
        super.Clear();
    }


    /* ************************************************************************ */
  /* Override specific member functions from ReallocableContainer             */
  /* ************************************************************************ */

    @Override
    @SuppressWarnings("unchecked")
    public void Realloc(Natural newsize) {
        long newCap = newsize.ToLong();
        if (newCap >= Integer.MAX_VALUE) {
            throw new ArithmeticException("Overflow: size cannot exceed Integer.MAX_VALUE!");
        }

        Data[] newArr = (Data[]) new Object[(int) newCap];

        if (arr != null && arr.length > 0) {
            int oldCap = arr.length;
            // CORREZIONE: Copia 'this.size' (elementi validi), non Capacity()
            int copyLength = (int) Math.min(this.size, newCap);

            // Srotola (unroll) il buffer circolare nel nuovo array lineare
            for (int i = 0; i < copyLength; i++) {
                // Usa l'indice logico 'i' per calcolare quello fisico vecchio
                int oldPhysIdx = (int) ((start + i) % oldCap);
                newArr[i] = arr[oldPhysIdx];
            }
        }

        arr = newArr;
        start = 0L; // Il nuovo array è lineare, quindi start torna a 0

        // Assicura che la dimensione non sia maggiore della nuova capacità
        if (this.size > newCap) {
            this.size = newCap;
        }
    }


  /* ************************************************************************ */
  /* Override specific member functions from ResizableContainer               */
  /* ************************************************************************ */

    @Override
    public void Expand(Natural n) {
        long nLong = n.ToLong();
        if (nLong < 0) { throw new IllegalArgumentException("Cannot expand by a negative number."); }

        long oldSize = this.size;
        long newSize = this.size + nLong;

        // Chiama Grow(n) (da ResizableContainer).
        // Questo potrebbe chiamare il nostro 'Realloc()' sovrascritto,
        // che srotolerebbe l'array e resetterebbe 'start' a 0.
        Grow(n);

        // Fa il null-out dei nuovi slot logici (da oldSize a newSize)
        // Questo è sicuro perché 'start' e 'arr.length' sono ora stabili
        // dopo la chiamata a Grow().
        if (arr != null && arr.length > 0) {
            for (long i = oldSize; i < newSize; i++) {
                // Calcola l'indice fisico basato su 'start' corrente
                int physIdx = (int) ((start + i) % arr.length);
                arr[physIdx] = null;
            }
        }

        this.size = newSize;
    }

    /**
     * (Implementazione) Rimuove 'n' elementi dalla fine logica del vettore.
     * @param n il numero di elementi da rimuovere.
     */
    @Override
    public void Reduce(Natural n) {
        long nLong = n.ToLong();
        if (nLong < 0) { throw new IllegalArgumentException("Cannot reduce by a negative number."); }
        if (nLong > this.size) {
            throw new IndexOutOfBoundsException("Cannot reduce by " + nLong + ", size is only " + this.size);
        }

        long newSize = this.size - nLong;

        // Fa il null-out degli elementi rimossi (per GC)
        // (da newSize a oldSize)
        if (arr != null && arr.length > 0) {
            for (long i = newSize; i < this.size; i++) {
                // Calcola l'indice fisico basato su 'start' corrente
                int physIdx = (int) ((start + i) % arr.length);
                arr[physIdx] = null;
            }
        }

        this.size = newSize;

        // Chiama Shrink() (da ResizableContainer).
        // Questo potrebbe chiamare il nostro 'Realloc()', srotolare
        // l'array e resettare 'start' a 0.
        Shrink();
    }

  /* ************************************************************************ */
  /* Specific member functions of Vector                                      */
  /* ************************************************************************ */

    @Override
    protected void ArrayAlloc(Natural newsize) {
        super.ArrayAlloc(newsize); // Alloca arr
        this.size = 0L;
        this.start = 0L;
    }

    @Override
    public void ShiftLeft(Natural pos, Natural num) {
        long startPos = pos.ToLong();
        long shift = num.ToLong();
        if (shift <= 0 || startPos < 0) return;
        if (startPos >= this.size) return;
        long readPos = startPos + shift;
        int len = 0;
        if (readPos < this.size) {
            len = (int) (this.size - readPos);
        }
        if (len > 0) {
            for (int i = 0; i < len; i++) {
                SetAt(GetAt(Natural.Of(readPos + i)), Natural.Of(startPos + i));
            }
        }
        Reduce(num);
    }


    /**
     * (Override) Ottimizzazione O(N) per lo shift di blocco.
     * Usa un loop O(N) basato su GetAt/SetAt (O(1))
     * invece del default O(N^2).
     */
    @Override
    public void ShiftRight(Natural pos, Natural num) {
        long startPos = pos.ToLong();
        long shift = num.ToLong();
        if (shift <= 0) return;

        if (startPos > this.size) {
            startPos = this.size;
        }

        long oldSize = this.size;

        Expand(num);

        long newSize = this.size;

        long reader = oldSize - 1;
        long writer = newSize - 1;

        while (reader >= startPos) {
            SetAt(GetAt(Natural.Of(reader)), Natural.Of(writer));
            reader--;
            writer--;
        }

        long endNull = startPos + shift;
        for (long i = startPos; i < endNull && i < newSize; i++) {
            SetAt(null, Natural.Of(i));
        }
    }
}

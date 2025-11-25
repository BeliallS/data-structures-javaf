package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.sequences.DynVector;

/**
 * Classe base astratta per un vettore circolare dinamico.
 * Gestisce la logica di ridimensionamento e la conversione da indici logici a fisici.
 *
 * @param <Data> Il tipo di dati memorizzati nel vettore.
 */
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

    /**
     * {@inheritDoc}
     */
    @Override
    public Natural Size() {
        return Natural.Of(this.size);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void Clear() {
        this.size = 0L;
        this.start = 0L;
        super.Clear();
    }

    /**
     * Rialloca il vettore con una nuova capacità.
     * <p>
     * Questo metodo gestisce la complessità della copia degli elementi da un buffer
     * circolare a un nuovo array lineare. Gli elementi vengono "srotolati"
     * dalla loro disposizione circolare e copiati in modo lineare nel nuovo array.
     *
     * @param newsize La nuova capacità del vettore.
     * @throws ArithmeticException se la nuova dimensione supera Integer.MAX_VALUE.
     */
    @Override
    @SuppressWarnings("unchecked")
    public void Realloc(Natural newsize) {
        long newCap = newsize.ToLong();
        if (newCap >= Integer.MAX_VALUE) {
            throw new ArithmeticException("Overflow: la dimensione non può superare Integer.MAX_VALUE!");
        }

        Data[] newArr = (Data[]) new Object[(int) newCap];

        if (arr != null && arr.length > 0) {
            int oldCap = arr.length;
            int copyLength = (int) Math.min(this.size, newCap);

            for (int i = 0; i < copyLength; i++) {
                int oldPhysIdx = (int) ((start + i) % oldCap);
                newArr[i] = arr[oldPhysIdx];
            }
        }

        arr = newArr;
        start = 0L;

        if (this.size > newCap) {
            this.size = newCap;
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void Expand(Natural n) {
        long nLong = n.ToLong();
        if (nLong < 0) { throw new IllegalArgumentException("Impossibile espandere di un numero negativo."); }

        long oldSize = this.size;
        long newSize = this.size + nLong;

        Grow(n);

        if (arr != null && arr.length > 0) {
            for (long i = oldSize; i < newSize; i++) {
                int physIdx = (int) ((start + i) % arr.length);
                arr[physIdx] = null;
            }
        }

        this.size = newSize;
    }

    /**
     * Rimuove 'n' elementi dalla fine logica del vettore.
     *
     * @param n il numero di elementi da rimuovere.
     */
    @Override
    public void Reduce(Natural n) {
        long nLong = n.ToLong();
        if (nLong < 0) { throw new IllegalArgumentException("Impossibile ridurre di un numero negativo."); }
        if (nLong > this.size) {
            throw new IndexOutOfBoundsException("Impossibile ridurre di " + nLong + ", la dimensione è solo " + this.size);
        }

        long newSize = this.size - nLong;

        if (arr != null && arr.length > 0) {
            for (long i = newSize; i < this.size; i++) {
                int physIdx = (int) ((start + i) % arr.length);
                arr[physIdx] = null;
            }
        }

        this.size = newSize;

        Shrink();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void ArrayAlloc(Natural newsize) {
        super.ArrayAlloc(newsize);
        this.size = 0L;
        this.start = 0L;
    }

    /**
     * {@inheritDoc}
     */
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
     * Esegue uno spostamento a destra degli elementi.
     * <p>
     * Questa è un'ottimizzazione O(N) per lo spostamento di blocco,
     * che utilizza GetAt/SetAt (O(1)) per evitare il default O(N^2).
     */
    @Override
    public void ShiftRight(Natural pos, Natural num) throws IndexOutOfBoundsException {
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

    @Override
    public void ShiftLastRight() {
        Expand(Natural.ONE);
    }
}

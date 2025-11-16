package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.containers.sequences.Vector;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;

/**
 * Classe base astratta per un vettore circolare a dimensione fissa (statico).
 *
 * @param <Data> Il tipo di dati memorizzati nel vettore.
 */
abstract public class CircularVectorBase<Data> extends VectorBase<Data> {

    protected long start = 0L;

    public CircularVectorBase() {
        super();
        start = 0L;
    }

    public CircularVectorBase(Natural size) {
        super(size);
        start = 0L;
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
            int copyLength = Math.min((int)Capacity().ToLong(), (int) newCap);

            for (int i = 0; i < copyLength; i++) {
                int oldPhysIdx = (int) ((start + i) % oldCap);
                newArr[i] = arr[oldPhysIdx];
            }
        }

        arr = newArr;
        start = 0L;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Data GetAt(Natural position) throws IndexOutOfBoundsException {
        long logIdx = ExcIfOutOfBound(position);
        if (arr.length == 0) {
            throw new IndexOutOfBoundsException("Impossibile eseguire GetAt da un vettore vuoto.");
        }
        int physIdx = (int) ((start + logIdx) % arr.length);
        return arr[physIdx];
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void SetAt(Data element, Natural position) throws IndexOutOfBoundsException {
        long logIdx = ExcIfOutOfBound(position);
        if (arr.length == 0) {
            throw new IndexOutOfBoundsException("Impossibile eseguire SetAt in un vettore vuoto.");
        }
        int physIdx = (int) ((start + logIdx) % arr.length);
        arr[physIdx] = element;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void ShiftLeft(Natural pos, Natural num) {
        if (pos.IsZero()) {
            long shift = num.ToLong();
            if (shift <= 0 || arr.length == 0) return;
            start = (start + shift) % arr.length;
        } else {
            super.ShiftLeft(pos, num);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void ShiftRight(Natural pos, Natural num) {
        if (pos.IsZero()) {
            // O(1) optimization: just move the 'start' pointer backward.
            long shift = num.ToLong();
            if (shift <= 0 || arr.length == 0) return;
            // The addition of arr.length ensures the result is non-negative before the modulo.
            this.start = (this.start - shift % arr.length + arr.length) % arr.length;
        } else {
            // For shifting a sub-section, the default O(N) logic is acceptable for now,
            // as optimizing it further is complex.
            super.ShiftRight(pos, num);
        }
    }
}

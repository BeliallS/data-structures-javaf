package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.containers.sequences.Vector;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;

/** Object: Abstract (static) circular vector base implementation. */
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

            int copyLength = Math.min((int)Capacity().ToLong(), (int) newCap);

            for (int i = 0; i < copyLength; i++) {

                int oldPhysIdx = (int) ((start + i) % oldCap);
                newArr[i] = arr[oldPhysIdx];
            }
        }

        arr = newArr;
        start = 0L;
    }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

    @Override
    public Data GetAt(Natural position) throws IndexOutOfBoundsException {
        long logIdx = ExcIfOutOfBound(position); // Indice logico
        if (arr.length == 0) {
            throw new IndexOutOfBoundsException("Cannot GetAt from an empty vector.");
        }
        // Calcola l'indice fisico
        int physIdx = (int) ((start + logIdx) % arr.length);
        return arr[physIdx];
    }

  /* ************************************************************************ */
  /* Override specific member functions from MutableSequence                  */
  /* ************************************************************************ */

    @Override
    public void SetAt(Data element, Natural position) throws IndexOutOfBoundsException {
        long logIdx = ExcIfOutOfBound(position); // Indice logico
        if (arr.length == 0) {
            throw new IndexOutOfBoundsException("Cannot SetAt in an empty vector.");
        }
        // Calcola l'indice fisico
        int physIdx = (int) ((start + logIdx) % arr.length);
        arr[physIdx] = element;
    }

  /* ************************************************************************ */
  /* Specific member functions of Vector                                      */
  /* ************************************************************************ */

    @Override
    public void ShiftRight(Natural pos, Natural num) {
        if (pos.IsZero()) {
            long shift = num.ToLong();
            if (shift <= 0 || arr.length == 0) return;

            int realShift = (int) (shift % arr.length);

            // 1. Muove il pointer indietro
            this.start = (this.start - realShift + arr.length) % arr.length;

            // 2. Null out dello spazio vuoto
            for (int i = 0; i < realShift; i++) {
                arr[(int) ((this.start + i) % arr.length)] = null;
            }
        } else {
            super.ShiftRight(pos, num);
        }
    }

    @Override
    public void ShiftLeft(Natural pos, Natural num) {
        if (pos.IsZero()) {
            long shift = num.ToLong();
            if (shift <= 0 || arr.length == 0) return;

            int realShift = (int) (shift % arr.length);

            // 1. Null-out dei spazi
            for (int i = 0; i < realShift; i++) {
                arr[(int) ((this.start + i) % arr.length)] = null;
            }

            // 2. Muove il pointer avanti
            this.start = (this.start + realShift) % arr.length;
        } else {
            super.ShiftLeft(pos, num);
        }
    }

}

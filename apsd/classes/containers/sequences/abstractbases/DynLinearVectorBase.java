package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.sequences.DynVector;

/** Object: Abstract dynamic linear vector base implementation. */
abstract public class DynLinearVectorBase<Data> extends LinearVectorBase<Data> implements DynVector<Data> {

    protected long size = 0L;

    public DynLinearVectorBase() {
        super();
        this.size = 0L;
    }

    public DynLinearVectorBase(Natural cap) {
        super(cap); // Alloca 'arr' con la capacità data
        this.size = 0L; // La dimensione iniziale è 0
    }

    @Override
    protected void ArrayAlloc(Natural newsize) {
        super.ArrayAlloc(newsize); // Alloca arr
        this.size = 0L; // Resetta la dimensione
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

        int copyLength = (int) Math.min(this.size, newCap);
        if (arr != null && copyLength > 0) {
            System.arraycopy(arr, 0, newArr, 0, copyLength);
        }

        arr = newArr;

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

        long newSize = this.size + nLong;

        Grow(n);

        // Null out
        for (long i = this.size; i < newSize && i < arr.length; i++) {
            arr[(int)i] = null;
        }

        this.size = newSize;
    }


    @Override
    public void Reduce(Natural n) {
        long nLong = n.ToLong();
        if (nLong < 0) { throw new IllegalArgumentException("Cannot reduce by a negative number."); }
        if (nLong > this.size) {
            throw new IndexOutOfBoundsException("Cannot reduce by " + nLong + ", size is only " + this.size);
        }

        long newSize = this.size - nLong;

        for (long i = newSize; i < this.size; i++) {
            arr[(int)i] = null;
        }

        this.size = newSize;

        Shrink();
    }

    @Override
    public void ShiftLastRight() {
        if (this.size > 0) {
            ShiftRight(Natural.Of(this.size - 1), Natural.ONE);
        } else {
            Expand(Natural.ONE);
        }
    }
}

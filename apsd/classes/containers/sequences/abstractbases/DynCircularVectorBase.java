package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.sequences.DynVector;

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

    @Override
    public Natural Size() {
        return Natural.Of(this.size);
    }

    @Override
    public void Clear() {
        this.size = 0L;
        this.start = 0L;
        super.Clear();
    }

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

    @Override
    protected void ArrayAlloc(Natural newsize) {
        super.ArrayAlloc(newsize);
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
        if (this.size > 0) {
            ShiftRight(Natural.Of(this.size - 1), Natural.ONE);
        } else {
            Expand(Natural.ONE);
        }
    }
}

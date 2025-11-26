package apsd.classes.containers.sequences;

import apsd.classes.containers.sequences.abstractbases.DynCircularVectorBase;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.sequences.DynVector;
import apsd.interfaces.containers.sequences.MutableSequence;

public class DynCircularVector<Data> extends DynCircularVectorBase<Data> {

    public DynCircularVector() {
        super();
    }

    public DynCircularVector(Natural inisize) {
        super(inisize);
    }

    public DynCircularVector(TraversableContainer<Data> con) {
        super(con.Size());
        final Natural index = new Natural(0L);
        con.TraverseForward(dat -> {
            arr[(int) index.Increment().ToLong()] = dat;
            return false; // Continua la traversata
        });
        this.size = index.ToLong();
    }

    @SuppressWarnings("unchecked")
    protected DynCircularVector(Data[] arr) {
        super();
        this.arr = (arr != null) ? arr : (Data[]) new Object[0];
        this.start = 0L;
        this.size = this.arr.length;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected MutableSequence<Data> NewVector(Data[] arr) {
        return new DynCircularVector<>(arr);
    }

    @Override
    public void InsertAt(Data element, Natural position) throws IndexOutOfBoundsException {
        long pos = position.ToLong();
        if (pos > this.size || pos < 0) {
            throw new IndexOutOfBoundsException("Cannot InsertAt position " + pos + "; size is " + this.size);
        }

        Grow(Natural.ONE);

        if (pos < this.size / 2) {
            this.start = (this.start - 1 + arr.length) % arr.length;
            for (long i = 0; i < pos; i++) {
                long oldPhysical = (this.start + 1 + i) % arr.length;
                long newPhysical = (this.start + i) % arr.length;
                arr[(int)newPhysical] = arr[(int)oldPhysical];
            }
        } else {
            for (long i = this.size - 1; i >= pos; i--) {
                long oldPhysical = (this.start + i) % arr.length;
                long newPhysical = (this.start + i + 1) % arr.length;
                arr[(int)newPhysical] = arr[(int)oldPhysical];
            }
        }

        long physicalIndex = (this.start + pos) % arr.length;
        arr[(int)physicalIndex] = element;

        this.size++;
    }

    @Override
    public Data AtNRemove(Natural position) throws IndexOutOfBoundsException {
        Data dat = GetAt(position);
        long pos = position.ToLong();

        if (pos == 0) {
            SetAt(null, Natural.ZERO);
            this.start = (this.start + 1) % arr.length;
        } else if (pos == this.size - 1) {
            SetAt(null, position);
        } else {
            for (long i = pos; i < this.size - 1; i++) {
                SetAt(GetAt(Natural.Of(i+1)), Natural.Of(i));
            }
            SetAt(null, Natural.Of(this.size - 1));
        }

        this.size--;
        Shrink();

        return dat;
    }

    @Override
    public DynVector<Data> SubVector(Natural from, Natural to) {
        return (DynCircularVector<Data>) SubSequence(from, to);
    }
}

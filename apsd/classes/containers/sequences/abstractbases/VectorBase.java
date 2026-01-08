package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.MutableNatural;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.containers.sequences.MutableSequence;
import apsd.interfaces.containers.sequences.Vector;

import java.util.NoSuchElementException;

/** Object: Abstract vector base implementation. */
abstract public class VectorBase<Data> implements Vector<Data> {

    protected Data[] arr;

    public VectorBase() {
        ArrayAlloc(Natural.ZERO);
    }

    public VectorBase(Natural size) {
        ArrayAlloc(size);
    }


    protected abstract MutableSequence<Data> NewVector(Data[] arr);

    @SuppressWarnings("unchecked")
    protected void ArrayAlloc(Natural newsize) {
        long size = newsize.ToLong();
        if (size >= Integer.MAX_VALUE) { throw new ArithmeticException("Overflow: size cannot exceed Integer.MAX_VALUE!"); }
        arr = (Data[]) new Object[(int) size];
    }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

    @Override
    public void Clear() {
        ArrayAlloc(Natural.Of(0));
    }

  /* ************************************************************************ */
  /* Override specific member functions from ResizableContainer               */
  /* ************************************************************************ */

    @Override
    public Natural Capacity() {
        if (arr == null) {
            return Natural.ZERO;
        }
        return Natural.Of(arr.length);
    }


    /* ************************************************************************ */
  /* Override specific member functions from IterableContainer                */
  /* ************************************************************************ */

    protected class VectorForwardIterator implements MutableForwardIterator<Data> {
        private long index = 0L;

        @Override
        public boolean IsValid() {
            // Chiama Size() della classe esterna (VectorBase)
            return (index < Size().ToLong());
        }

        @Override
        public void Reset() {
            index = 0L;
        }

        @Override
        public Data GetCurrent() throws NoSuchElementException {
            if (!IsValid()) {
                throw new NoSuchElementException("ForwardIterator: iteratore non valido (GetCurrent).");
            }
            // Chiama GetAt() della classe esterna (VectorBase)
            return GetAt(Natural.Of(index));
        }

        @Override
        public Data DataNNext() throws NoSuchElementException {
            Data dat = GetCurrent(); // Controlla IsValid() e ottiene il dato
            index++;
            return dat;
        }

        @Override
        public void SetCurrent(Data dat) throws NoSuchElementException {
            if (!IsValid()) {
                throw new NoSuchElementException("ForwardIterator: iteratore non valido (SetCurrent).");
            }
            // Chiama SetAt() della classe esterna (VectorBase)
            SetAt(dat, Natural.Of(index));
        }
    }

    protected class VectorBackwardIterator implements MutableBackwardIterator<Data> {
        // Parte dall'ultimo elemento valido
        private long index = Size().ToLong() - 1;

        @Override
        public boolean IsValid() {
            return (index >= 0);
        }

        @Override
        public void Reset() {
            // Chiama Size() della classe esterna (VectorBase)
            this.index = Size().ToLong() - 1;
        }

        @Override
        public Data GetCurrent() throws NoSuchElementException {
            if (!IsValid()) {
                throw new NoSuchElementException("BackwardIterator: iteratore non valido (GetCurrent).");
            }
            // Chiama GetAt() della classe esterna (VectorBase)
            return GetAt(Natural.Of(index));
        }

        @Override
        public Data DataNPrev() throws NoSuchElementException {
            Data dat = GetCurrent(); // Controlla IsValid() e ottiene il dato
            index--; // Arretra
            return dat;
        }

        @Override
        public void SetCurrent(Data dat) throws NoSuchElementException {
            if (!IsValid()) {
                throw new NoSuchElementException("BackwardIterator: iteratore non valido (SetCurrent).");
            }
            // Chiama SetAt() della classe esterna (VectorBase)
            SetAt(dat, Natural.Of(index));
        }
    }


    @Override
    public MutableForwardIterator<Data> FIterator(){
        return new VectorForwardIterator();
    }

    @Override
    public MutableBackwardIterator<Data> BIterator(){
        return new VectorBackwardIterator();
    }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

    @Override
    public abstract Data GetAt(Natural position) throws IndexOutOfBoundsException;

  /* ************************************************************************ */
  /* Override specific member functions from MutableSequence                  */
  /* ************************************************************************ */

    @Override
    public abstract void SetAt(Data element, Natural position) throws IndexOutOfBoundsException;

    @SuppressWarnings("unchecked")
    @Override
    public MutableSequence<Data> SubSequence(Natural from, Natural to) {
        if(from.ToLong() < 0L || from.ToLong() > to.ToLong() || to.ToLong() > Size().ToLong() || to.ToLong() < 0L){
            throw new IndexOutOfBoundsException("SubSeq indices out of bounds");
        }
        Data[] subArr = (Data[]) new Object[(int)(to.ToLong() - from.ToLong() +1)];
        for(long i = from.ToLong(); i<=to.ToLong(); i++){
            subArr[(int)(i - from.ToLong())] = GetAt(Natural.Of(i));
        }
        return NewVector(subArr);
    }


}

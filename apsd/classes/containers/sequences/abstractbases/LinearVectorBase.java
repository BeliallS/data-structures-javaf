package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;

/** Object: Abstract (static) linear vector base implementation. */
abstract public class LinearVectorBase<Data> extends VectorBase<Data>{

    public LinearVectorBase() {
        super();
    }

    public LinearVectorBase(Natural size) {
        super(size);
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

        // Copia i vecchi elementi (arr è ereditato da VectorBase)
        if (arr != null) {
            int copyLength = Math.min(arr.length, (int) newCap);
            System.arraycopy(arr, 0, newArr, 0, copyLength);
        }

        arr = newArr;
    }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

    @Override
    public Data GetAt(Natural position) throws IndexOutOfBoundsException {
        return arr[(int) ExcIfOutOfBound(position)];
    }

  /* ************************************************************************ */
  /* Override specific member functions from MutableSequence                  */
  /* ************************************************************************ */

    @Override
    public void SetAt(Data element, Natural position) throws IndexOutOfBoundsException {
        arr[(int) ExcIfOutOfBound(position)] = element;
    }

}

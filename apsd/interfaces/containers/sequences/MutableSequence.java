package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.MutableIterableContainer;
import apsd.interfaces.containers.iterators.MutableForwardIterator;

/** Interface: Sequence & MutableIterableContainer con supporto alla scrittura tramite posizione. */
public interface MutableSequence<Data> extends Sequence<Data>, MutableIterableContainer<Data> {

    default void SetAt(Data element, Natural position) throws IndexOutOfBoundsException {
        ExcIfOutOfBound(position);

        MutableForwardIterator<Data> iter = FIterator();

        iter.Reset();
        iter.Next(position);

        iter.SetCurrent(element);
    }

    default Data GetNSetAt(Data element, Natural position) throws IndexOutOfBoundsException {
        ExcIfOutOfBound(position);

        MutableForwardIterator<Data> iter = FIterator();

        iter.Reset();
        iter.Next(position);

        Data oldElement = iter.GetCurrent();
        iter.SetCurrent(element);

        return oldElement;
    }


    default void SetFirst(Data element) throws IndexOutOfBoundsException {
        SetAt(element, Natural.ZERO);
    }


    default Data GetNSetFirst(Data element) throws IndexOutOfBoundsException {
        return GetNSetAt(element, Natural.ZERO);
    }


    default void SetLast(Data element) throws IndexOutOfBoundsException {
        if (IsEmpty()) {
            throw new IndexOutOfBoundsException("Sequence is empty"); //****
        }
        SetAt(element, Size().Decrement());
    }

    default Data GetNSetLast(Data element) throws IndexOutOfBoundsException {
        if (IsEmpty()) {
            throw new IndexOutOfBoundsException("Sequence is empty"); //***
        }
        return GetNSetAt(element, Size().Decrement());
    }

    default void Swap(Natural firstPos, Natural secondPos) throws IndexOutOfBoundsException {
        Data placeholder = GetAt(firstPos); // elemento in firstPost salvato
        SetAt(GetAt(secondPos), firstPos); // Settiamo l'elemento della seconda posizione nella prima
        SetAt(placeholder, secondPos); // Settiamo l'elemento della prima posizione nella seconda
    }


   /* ************************************************************************ */
   /* Override specific member functions from Sequence                         */
   /* ************************************************************************ */

    MutableSequence<Data> SubSequence (Natural from, Natural to);

}


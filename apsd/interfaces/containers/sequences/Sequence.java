package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.IterableContainer;
import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;

import java.util.Objects;

/** Interface: IterableContainer con supporto alla lettura e ricerca tramite posizione. */
public interface Sequence<Data> extends IterableContainer<Data>{

    default Data GetAt(Natural position) throws IndexOutOfBoundsException {
        ExcIfOutOfBound(position);

        ForwardIterator<Data> iter = FIterator();

        iter.Reset();
        iter.Next(position);

        return iter.GetCurrent();
    }

    default Data GetFirst() throws IndexOutOfBoundsException{
        if(IsEmpty()) throw new IndexOutOfBoundsException("Sequenza empty");
        return GetAt(Natural.ZERO);
    }

    default Data GetLast() throws IndexOutOfBoundsException{
        if (IsEmpty()) {
            throw new IndexOutOfBoundsException("Cannot GetLast from an empty sequence.");
        }

        return GetAt(Size().Decrement());
    }

    default Natural Search(Data dat) {
        Box<Natural> idx = new Box<>(Natural.ZERO);
        boolean found = TraverseForward(elem -> {
            if (Objects.equals(elem, dat)) {
                return true;
            }
            idx.Set(idx.Get().Increment());
            return false;
        });

        if (found) {
            return idx.Get();
        } else {
            return Size();
        }
    }

    default boolean IsInBound(Natural position){
        if(position == null){
            return false;
        }
        return position.ToLong() < Size().ToLong();
    }

    default long ExcIfOutOfBound(Natural num) throws IndexOutOfBoundsException {
        if (num == null) throw new NullPointerException("Natural number cannot be null!");
        long idx = num.ToLong();
        long size = Size().ToLong();
        if (idx >= size) throw new IndexOutOfBoundsException("Index out of bounds: " + idx + "; Size: " + size + "!");
        return idx;
    }

    Sequence<Data> SubSequence(Natural from, Natural to);

}
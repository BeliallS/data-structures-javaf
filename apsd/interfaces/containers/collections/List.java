package apsd.interfaces.containers.collections;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.sequences.InsertableAtSequence;
import apsd.interfaces.containers.sequences.MutableSequence;


public interface List<Data> extends MutableSequence<Data>, InsertableAtSequence<Data>, Chain<Data> {

    /**
     * Implementazione di Sublist tramite subsequence e cast
     */
    default List<Data> SubList(Natural from, Natural to) {
        return (List<Data>) SubSequence(from, to);
    }

    /* ************************************/
    /* Override specific member functions */
    /* ************************************/

    /**
     * Implementazione di Insert tramite InsertFirst
     */
    @Override
    default boolean Insert(Data dat) {
        InsertFirst(dat);
        return true;
    }

}
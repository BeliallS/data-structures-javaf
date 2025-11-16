package apsd.interfaces.containers.collections;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.sequences.InsertableAtSequence;
import apsd.interfaces.containers.sequences.MutableSequence;


public interface List<Data> extends MutableSequence<Data>, InsertableAtSequence<Data>, Chain<Data> {

    /**
     * Metodo di comodo. Delega al metodo NERO 'SubSequence'
     * e fa un cast, fidandosi che la classe concreta
     * restituisca una List.
     */
    default List<Data> SubList(Natural from, Natural to) {
        return (List<Data>) SubSequence(from, to);
    }

    /* ************************************/
    /* Override specific member functions */
    /* ************************************/

    /**
     * Sovrascrive il metodo NERO 'Insert(dat)' ereditato da Chain/Set.
     * Lo implementiamo mappandolo a 'InsertAt(dat, Size())'.
     * Dobbiamo restituire 'true' per rispettare il contratto di InsertableContainer.
     */
    @Override
    default boolean Insert(Data dat) {
        InsertFirst(dat);
        return true; // Contratto di InsertableContainer
    }

}
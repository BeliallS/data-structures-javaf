package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;

/** Interface: Sequence con supporto all'inserimento di un dato tramite posizione. */
public interface InsertableAtSequence<Data> extends Sequence<Data>{


  void InsertAt(Data element, Natural position) throws IndexOutOfBoundsException;

  default void InsertFirst(Data element) {
      InsertAt(element, Natural.ZERO);
  }

  default void InsertLast(Data element){
      InsertAt(element, Size()); //***
  }

}

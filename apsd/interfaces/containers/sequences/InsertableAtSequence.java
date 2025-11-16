package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;

/** Interface: Sequence con supporto all'inserimento di un dato tramite posizione. */
public interface InsertableAtSequence<Data> extends Sequence<Data>{

    /**
     * Inserisce un elemento in una determinata posizione
     * Metodo astratto che deve essere implementato in futuro
     * @param element elemento da inserire
     * @param position indice
     * @throws IndexOutOfBoundsException se fuori dai limiti
     */
  void InsertAt(Data element, Natural position) throws IndexOutOfBoundsException;

    /**
     * Inserisce un elemento nella prima posizione
     * @param element da inserire
     */
  default void InsertFirst(Data element) {
      InsertAt(element, Natural.ZERO);
  }

    /**
     * Inserisce un elemento nell'ultima posizione
     * @param element da inserire
     */
  default void InsertLast(Data element){
      InsertAt(element, Size()); //***
  }

}

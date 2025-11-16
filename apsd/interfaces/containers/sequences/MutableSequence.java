package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.MutableIterableContainer;
import apsd.interfaces.containers.iterators.MutableForwardIterator;

/** Interface: Sequence & MutableIterableContainer con supporto alla scrittura tramite posizione. */
public interface MutableSequence<Data> extends Sequence<Data>, MutableIterableContainer<Data>{


    /**
     * Modifica l'elemento alla posizione specificata.
     * @param element l'elemento da impostare.
     * @param position l'indice dell'elemento da modificare.
     * @throws IndexOutOfBoundsException se la posizione è fuori dai limiti (position >= Size()).
     */
  default void SetAt(Data element, Natural position) throws IndexOutOfBoundsException {
    ExcIfOutOfBound(position);
    MutableForwardIterator<Data> iter = FIterator();
    iter.Reset();
    iter.Next(position);
    iter.SetCurrent(element);
  }

    /**
     * Modifica l'elemento nell'indice dato e restituisce il old elemento
     * @param element il nuovo elemento
     * @param position l'indice dell'elemento da modificare
     * @return il old elemento
     * @throws IndexOutOfBoundsException se la posizione è fuori dai limiti
     */
  default Data GetNSetAt(Data element, Natural position) throws IndexOutOfBoundsException {
    ExcIfOutOfBound(position);
    MutableForwardIterator<Data> iter = FIterator();
    iter.Reset();
    iter.Next(position);
    Data oldElement = iter.GetCurrent();
    iter.SetCurrent(element);
    return oldElement;
  }

    /**
     * Modifica il primo indice di una sequenza con un elemento dato
     * @param element l'elemento
     * @throws IndexOutOfBoundsException se la posizione è fuori dai limiti
     */
  default void SetFirst(Data element) throws IndexOutOfBoundsException {
      SetAt(element, Natural.ZERO);
  }

    /**
     * Modifica l'elemento nell'indice 0 e restituisce il old elemento
     * @param element il nuovo elemento
     * @return il old elemento
     * @throws IndexOutOfBoundsException se la posizione è fuori dai limiti
     */
  default Data GetNSetFirst(Data element) throws IndexOutOfBoundsException {
      return GetNSetAt(element, Natural.ZERO);
  }

    /**
     * Modifica l'ultimo elemento della sequenza
     * @param element il nuovo elemento
     * @throws IndexOutOfBoundsException se la posizione è fuori dai limiti
     */
  default void SetLast(Data element) throws IndexOutOfBoundsException {
      if (IsEmpty()) {
          throw new IndexOutOfBoundsException("Sequence is empty"); //****
      }
      SetAt(element, Size().Decrement());
  }

    /**
     * Modifica l'ultimo elemento della sequenza e restituisce il vecchio elemento
     * @param element il nuovo elemento
     * @return il vecchio ultimo elemento
     * @throws IndexOutOfBoundsException se la sequenza è vuota
     */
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

    MutableSequence<Data> SubSequence(Natural from, Natural to);



}

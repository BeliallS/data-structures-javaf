package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;

// NOTE: CONTROLLARE USO DI EXCEPTION
/** Interface: Sequence con supporto alla rimozione di un dato tramite posizione. */
public interface RemovableAtSequence<Data> extends Sequence<Data> {

    /**
     * Rimuove un elemento alla posizione specificata
     * @param position l'indice dell'elemento da rimuovere
     * @throws IndexOutOfBoundsException se la posizione è fuori dai limiti
     */
  default void RemoveAt(Natural position) throws IndexOutOfBoundsException{
      AtNRemove(position);
  }

    /**
     * Rimuove un elemento alla posizione specificata e lo restituisce.
     * Metodo astratto che classi come DynVector devono implementare.
     * @param position l'indice dell'elemento da rimuovere
     * @return l'elemento che è stato rimosso
     * @throws IndexOutOfBoundsException se la posizione è fuori dai limiti
     */
  Data AtNRemove(Natural position) throws IndexOutOfBoundsException;

    /**
     * Rimuove il primo elemento della sequenza
     * @throws IndexOutOfBoundsException se la sequenza è vuota
     */
  default void RemoveFirst(){
      if (IsEmpty()) {
          throw new IndexOutOfBoundsException("Empty");
      }
      AtNRemove(Natural.ZERO);
  }

    /**
     * Rimuove il primo elemento della sequenza e lo restituisce
     * @return l'elemento che è stato rimosso
     * @throws IndexOutOfBoundsException se la sequenza è vuota
     */
  default Data FirstNRemove() throws IndexOutOfBoundsException{
      if (IsEmpty()) {
          return null;
      }
      return AtNRemove(Natural.ZERO);
  }

    /**
     * Rimuove l'ultimo elemento della sequenza
     * @throws IndexOutOfBoundsException se la sequenza è vuota
     */
  default void RemoveLast()throws IndexOutOfBoundsException{
      if (IsEmpty()) {
          throw new IndexOutOfBoundsException("Empty");
      }
      RemoveAt(Size().Decrement());
  }

    /**
     * Rimuove l'ultimo elemento della sequenza e lo restituisce
     * @return l'elemento che è stato rimosso
     * @throws IndexOutOfBoundsException se la sequenza è vuota
     */
  default Data LastNRemove() throws IndexOutOfBoundsException {
      if (IsEmpty()) {
          return null;
      }
      return AtNRemove(Size().Decrement());
  }

}

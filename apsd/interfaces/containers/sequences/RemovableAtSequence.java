package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;

// NOTE: CONTROLLARE USO DI EXCEPTION
/** Interface: Sequence con supporto alla rimozione di un dato tramite posizione. */
public interface RemovableAtSequence<Data> extends Sequence<Data> {


  default void RemoveAt(Natural position) throws IndexOutOfBoundsException{
      AtNRemove(position);
  }

  Data AtNRemove(Natural position) throws IndexOutOfBoundsException;

  default void RemoveFirst(){
      if (IsEmpty()) {
          throw new IndexOutOfBoundsException("Empty");
      }
      AtNRemove(Natural.ZERO);
  }


  default Data FirstNRemove() throws IndexOutOfBoundsException{
      if (IsEmpty()) {
          return null;
      }
      return AtNRemove(Natural.ZERO);
  }


  default void RemoveLast()throws IndexOutOfBoundsException{
      if (IsEmpty()) {
          throw new IndexOutOfBoundsException("Empty");
      }
      RemoveAt(Size().Decrement());
  }


  default Data LastNRemove() throws IndexOutOfBoundsException {
      if (IsEmpty()) {
          return null;
      }
      return AtNRemove(Size().Decrement());
  }

}

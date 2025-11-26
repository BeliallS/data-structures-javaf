package apsd.interfaces.containers.iterators;

import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Predicate;

/** Interface: Iteratore in avanti. */
public interface ForwardIterator<Data> extends Iterator<Data> {


  default void Next(){
      DataNNext();
  }

  default void Next(Natural n) {
      if (n == null) {
          throw new NullPointerException("Natural non può essere null.");
      }
      for (long i = 0; i < n.ToLong() && IsValid(); ++i) {
          Next();
      }
  }


  Data DataNNext() throws java.util.NoSuchElementException;

  default boolean ForEachForward(Predicate<Data> fun) {
      if (fun != null) {
          while (IsValid()) {
              if (fun.Apply(DataNNext())) {  //Ottiene il dato corrente e avanza, applicando la funzione in ogni dato corrente
                  return true; // Interrotto
              }
          }
      }
      return false; // Non interrotto
  }

}

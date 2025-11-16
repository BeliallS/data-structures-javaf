package apsd.interfaces.containers.iterators;

import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Predicate;

/** Interface: Iteratore in avanti. */
public interface ForwardIterator<Data> extends Iterator<Data> {
    /**
     *  Avanza l'iteratore all'elemento successivo.
     */
  default void Next(){
      DataNNext();
  }

  /**
   * Avanza l'iteratore di 'n' posizioni.
   * @param n il numero di passi da avanzare.
   */
  default void Next(Natural n) {
      if (n == null) {
          throw new NullPointerException("Natural non può essere null.");
      }
      for (long i = 0; i < n.ToLong() && IsValid(); ++i) {
          Next();
      }
  }

  /**
   * Restituisce l'elemento corrente e avanza l'iteratore.
   * @return l'elemento che era corrente prima dell'avanzamento.
   * @throws java.util.NoSuchElementException se l'iteratore non è valido (IsValid() == false).
   */
  Data DataNNext() throws java.util.NoSuchElementException;

  /**
   * Esegue un'azione per ogni elemento rimanente, finché l'azione non restituisce 'true'.
   * @param fun il predicato da applicare.
   * @return 'true' se l'attraversamento è stato interrotto, 'false' altrimenti.
   */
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

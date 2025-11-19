package apsd.interfaces.containers.collections;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ClearableContainer;
import apsd.interfaces.containers.base.InsertableContainer;
import apsd.interfaces.containers.base.IterableContainer;
import apsd.interfaces.containers.base.RemovableContainer;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.traits.Predicate;

public interface Collection<Data> extends ClearableContainer, InsertableContainer<Data>, RemovableContainer<Data>, IterableContainer<Data>{

    /**
     * Rimuove dalla collezione tutti gli elementi che non soddisfano il predicato/funzione
     * @param fun Il predicato/funzione da applicare
     * @return true se la collezione è stata modificata, false altrimenti
     */
    default boolean Filter(Predicate<Data> fun) {
        Natural oldsize = Size();
        if (fun != null) { // Null check
            ForwardIterator<Data> itr = FIterator(); // iteratore
            while (itr.IsValid()) { // itera finche ci sono elementi
                Data dat = itr.GetCurrent(); // prende il dato
                if (fun.Apply(dat)) {
                    // Elemento soddisfa il predicato
                    itr.Next();
                } else {
                    // Elemento non soddisfa, rimuovilo
                    Remove(dat);
                    // Iteratore non più valido, dobbiamo resettare il iteratore
                    itr.Reset();
                }
            }
        }
        // Confrontiamo le dimensioni per vedere se qualcosa è cambiato
        return !Size().equals(oldsize);
    }


  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

  default void Clear(){
      ForwardIterator<Data> iter = FIterator();
      while(iter.IsValid()){ // itera while ci sono elementi
          Remove(iter.GetCurrent()); // getCurrent e remove
          iter.Reset(); // RESET DI ITERATORE
      }
  }

}

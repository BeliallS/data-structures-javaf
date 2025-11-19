package apsd.interfaces.containers.base;

import apsd.classes.utilities.Box;
import apsd.classes.utilities.MutableNatural;
import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Accumulator;
import apsd.interfaces.traits.Predicate;

/** Interface: MembershipContainer con supporto all'attraversamento. */
public interface TraversableContainer<Data> extends MembershipContainer<Data>{

    /**
     * Attraversa il contenitore in avanti
     * @param fun La funzione da applicare. Se 'fun' ritorna 'true', l'attraversamento si interrompe
     * @return 'true' se l'attraversamento è stato interrotto, 'false' altrimenti
     */
    boolean TraverseForward(Predicate<Data> fun);

    /**
     * Attraversa il contenitore all'indietro
     * @param fun La funzione da applicare. Se 'fun' ritorna 'true', l'attraversamento si interrompe
     * @return 'true' se l'attraversamento è stato interrotto, 'false' altrimenti
     */
    boolean TraverseBackward(Predicate<Data> fun);

    /**
     * Applica un accumulatore a tutti gli elementi in ordine in avanti (Fold/Reduce)
     * @param fun La funzione accumulatore
     * @param ini Il valore iniziale dell'accumulatore
     * @return Il valore finale accumulato
     */
    default <Acc> Acc FoldForward(Accumulator<Data, Acc> fun, Acc ini) {
        final Box<Acc> acc = new Box<>(ini); // Lambda, TF, Effectively final
        if (fun != null) { // Null Check
            TraverseForward(dat -> {
                // Aggiornamento della box ad ogni passo
                acc.Set(fun.Apply(dat, acc.Get()));
                return false; // Continua a traversare
            });
        }
        return acc.Get();
    }

    /**
     * Applica un accumulatore a tutti gli elementi in ordine all'indietro
     * @param fun La funzione accumulatore
     * @param ini Il valore iniziale dell'accumulatore
     * @return Il valore finale accumulato
     */
    default <Acc> Acc FoldBackward(Accumulator<Data, Acc> fun, Acc ini) {
        final Box<Acc> acc = new Box<>(ini); // Lambda, TF, Effectively final
        if (fun != null) { // Null Check
            TraverseBackward(dat -> {
                // Aggiornamento della box ad ogni passo
                acc.Set(fun.Apply(dat, acc.Get()));
                return false; // Continua a traversare
            });
        }
        return acc.Get();
    }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

    /**
     * Implementa Size() usando TraverseForward e un contatore MutableNatural
     * @return Il numero di elementi nel contenitore
     */
    @Override
    default Natural Size() {
        final MutableNatural count = new MutableNatural(0L);

        // Attraversamento
        TraverseForward(dat -> {
            count.Increment(); // ++ contatore
            return false;  // Continua TF
        });
        return count.ToNatural(); // MutableNatural to Natural
    }

  /* ************************************************************************ */
  /* Override specific member functions from MembershipContainer              */
  /* ************************************************************************ */

    /**
     * Implementa Exists usando TraverseForward come ricerca
     * @param dat il dato da cercare
     * @return true se il dato è presente, false altrimenti
     */
    @Override
    default boolean Exists(Data dat) {
        return TraverseForward(element -> { // true se trova qualcosa (si interrompe), false se no
            if (dat == null) { // Null check
                return (element == null);
            } else { // Controllo
                return dat.equals(element);
            }
        });
    }

}

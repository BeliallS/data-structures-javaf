package apsd.interfaces.containers.base;

import apsd.classes.utilities.Box;

/** Interface: Container con supporto all'inserimento di un dato. */
public interface InsertableContainer<Data> extends Container {

    /**
     * Inserisce un dato nel contenitore
     * @param element il dato da inserire
     * @return true se l'inserimento ha avuto successo, false altrimenti
     */
    boolean Insert(Data element);

    /**
     * Tenta di inserire tutti gli elementi da un altro contenitore (other container)
     * Continua anche se alcuni inserimenti falliscono
     * @param otherContainer il contenitore da cui inserire gli elementi
     * @return true se almeno un inserimento ha avuto successo e ha modificato il contenitore
     */
    default boolean InsertAll(TraversableContainer<Data> otherContainer) {
        final Box<Boolean> changed = new Box<>(false); // Riferimento mutabile, lambda, effectively final thing

        if (otherContainer != null) { // Null check
            otherContainer.TraverseForward(dat -> { // Scorre tutti gli elementi nell'altro contenitore
                if (this.Insert(dat)) { // Tentativo di inserire l'elemento
                    changed.Set(true); // Contenitore cambiato
                }
                return false; // False per continuare l'attraversamento (TF si ferma se true)
            });
        }
        return changed.Get(); // Restituisce il valore finale del box (bool)
    }

    /**
     * Tenta di inserire elementi da un altro contenitore finché
     * almeno un inserimento non ha successo.
     * @param otherContainer il contenitore da cui inserire gli elementi
     * @return true se almeno un inserimento ha avuto successo
     */
    default boolean InsertSome(TraversableContainer<Data> otherContainer) {
        if (otherContainer == null) { // Null check
            return false;
        }

        // Lamda notation, applica Insert su ogni elemento dell'altro container, se Insert -> True --->> TF true,
        // si interrompe
        return otherContainer.TraverseForward(this::Insert);
    }

}

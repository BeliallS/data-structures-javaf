package apsd.interfaces.containers.base;

import apsd.classes.utilities.Box;

/** Interface: Container con supporto all'inserimento di un dato. */
public interface InsertableContainer<Data> extends Container {

    /**
     * Inserisce un dato nel contenitore.
     * @param element il dato da inserire.
     * @return true se l'inserimento ha avuto successo, false altrimenti.
     */
    boolean Insert(Data element);

    /**
     * Tenta di inserire tutti gli elementi da un altro contenitore
     * Continua anche se alcuni inserimenti falliscono
     * @param otherContainer il contenitore da cui inserire gli elementi
     * @return true se *almeno un* inserimento ha avuto successo e ha modificato il contenitore
     */
    default boolean InsertAll(TraversableContainer<Data> otherContainer) {
        final Box<Boolean> changed = new Box<>(false);

        if (otherContainer != null) {
            otherContainer.TraverseForward(dat -> {
                if (this.Insert(dat)) {
                    changed.Set(true);
                }
                return false;
            });
        }
        return changed.Get();
    }

    /**
     * Tenta di inserire elementi da un altro contenitore finché
     * *almeno un* inserimento non ha successo.
     * @param otherContainer il contenitore da cui inserire gli elementi
     * @return true se *almeno un* inserimento ha avuto successo.
     */
    default boolean InsertSome(TraversableContainer<Data> otherContainer) {
        if (otherContainer == null) {
            return false;
        }
        return otherContainer.TraverseForward(this::Insert);
    }

}

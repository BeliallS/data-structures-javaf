package apsd.interfaces.containers.base;

import apsd.classes.utilities.Natural;

/** Interface: Container, la base di tutti i contenitori. */
public interface Container {

    /**
     * @return Il numero di elementi nel contenitore (valore non negativo, metodo implementato in altre classi).
     */
    Natural Size();

    /**
     * @return true se il contenitore è vuoto (Size() == 0), false altrimenti.
     */
    default boolean IsEmpty() {
        return (Size().IsZero());
    }

}

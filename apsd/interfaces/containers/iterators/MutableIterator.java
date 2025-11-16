package apsd.interfaces.containers.iterators;

/** Interface: Iteratore mutabile. */
public interface MutableIterator<Data> extends Iterator<Data>{

    /**
     * Modifica l'elemento attualmente puntato dall'iteratore.
     * @param dat il nuovo valore per l'elemento corrente.
     * @throws java.util.NoSuchElementException se l'iteratore non è valido (IsValid() == false).
     */
    void SetCurrent(Data dat) throws java.util.NoSuchElementException;

}

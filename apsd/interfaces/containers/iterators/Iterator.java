package apsd.interfaces.containers.iterators;

/** Interface: Iteratore arbitrario. */
public interface Iterator<Data> {

    /**
     * Verifica se l'iteratore è attualmente in una posizione valida.
     * @return true se l'iteratore punta a un elemento valido, false altrimenti.
     */
    boolean IsValid();

    /**
     * Resetta l'iteratore alla sua posizione iniziale.
     */
    void Reset();

    /**
     * Restituisce l'elemento attualmente puntato dall'iteratore.
     * @return l'elemento corrente.
     * @throws java.util.NoSuchElementException se l'iteratore non è valido (IsValid() == false).
     */
    Data GetCurrent() throws java.util.NoSuchElementException;

}

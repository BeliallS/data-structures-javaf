package apsd.interfaces.containers.base;


import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Reallocable;


/** Interface: ClearableContainer che è anche Reallocable. */
public interface ReallocableContainer extends ClearableContainer, Reallocable {

    double GROW_FACTOR = 2.0; // Must be strictly greater than 1.
    double SHRINK_FACTOR = 2.0; // Must be strictly greater than 1.

    /**
     * @return La capacità attuale del contenitore (un valore non-negativo)
     */
    Natural Capacity();

    /**
     * Espande la capacità del contenitore
     */
    default void Grow() {
        Grow(Natural.ZERO);
    }

    /**
     * Espande la capacità del contenitore per far spazio ad almeno 'num' nuovi elementi.
     * * @param num il numero di nuovi elementi per cui fare spazio
     */
    default void Grow(Natural num) {
        long currentCapacity = Capacity().ToLong();
        long newRequiredSize = Size().ToLong() + num.ToLong(); // Dimensione logica minima richiesta

        // 1. Calcola la nuova capacità con il fattore di crescita, ARROTONDANDO PER ECCESSO (ceil)
        double tempCapacity = newRequiredSize * GROW_FACTOR;
        long newCapacity = (long) Math.ceil(tempCapacity);

        // 2. Controllo Casi Limite
        if (newCapacity < newRequiredSize) {
            // Questa condizione può avvenire se l'arrotondamento o il calcolo floating-point
            // è imperfetto o se il GROW_FACTOR è < 1.0. Assicuriamoci almeno la dimensione richiesta.
            newCapacity = newRequiredSize;
        }

        if (newCapacity == 0) {
            newCapacity = 1;
        }

        // 3. Controllo Overflow / Limite Massimo di Array
        // Un array Java standard non può superare Integer.MAX_VALUE (circa 2.1 miliardi).
        // Usiamo Long.MAX_VALUE come limite teorico, ma se l'array è di oggetti standard,
        // Integer.MAX_VALUE è il limite pratico.
        if (newCapacity > Integer.MAX_VALUE) {
            newCapacity = Integer.MAX_VALUE;
        }

        // 4. Esegue Realloc solo se necessario
        if (newCapacity > currentCapacity) {
            Realloc(Natural.Of(newCapacity));
        }
    }

    /**
     * Riduce la capacità del contenitore
     */
    default void Shrink() {
        long currentCapacity = Capacity().ToLong(); // Prende la capacita' attuale
        long currentSize = Size().ToLong(); // Prende il current size

        // Calcola la nuova capacità, ARROTONDANDO PER DIFETTO (floor)
        long newCap = (long) Math.floor(currentCapacity / SHRINK_FACTOR);

        if (newCap < currentSize) {
            // Se la capacita' nuova e' minore di current size,
            // si imposta alla dimensione attuale per prevenire la perdita di dati.
            newCap = currentSize;
        }

        // Se la capacita nuova è effettivamente minore di quella attuale, esegui Realloc
        if (newCap < currentCapacity) {
            Realloc(Natural.Of(newCap)); // Realloc per ridurre lo spazio
        }
    }

    /* ************************************************************************ */
    /* Override specific member functions from Container                        */
    /* ************************************************************************ */

    /**
     * Fornisce un'implementazione di default per Size() ((In questo punto di asttrazione Size = Capacity))
     * @return La capacità del contenitore
     **/
    @Override
    default Natural Size(){
        return Capacity();
    }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */


    /**
     * Fornisce un'implementazione di default per Clear()
     * Realloc a 0, sara' override piu' avanti
     */
    default void Clear(){
        Realloc(Natural.ZERO);
    }

}

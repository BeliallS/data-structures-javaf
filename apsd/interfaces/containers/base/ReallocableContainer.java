package apsd.interfaces.containers.base;


import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Reallocable;


/** Interface: ClearableContainer che è anche Reallocable. */
public interface ReallocableContainer extends ClearableContainer, Reallocable {

    double GROW_FACTOR = 2.0; // Must be strictly greater than 1.
    double SHRINK_FACTOR = 2.0; // Must be strictly greater than 1.

    /**
     * @return La capacità attuale del contenitore (un valore non-negativo).
     */
    Natural Capacity();

    /**
     * Espande la capacità del contenitore
     */
    default void Grow() {
        Grow(Natural.ZERO);
    }

    /**
     * Espande la capacità del contenitore per far spazio ad almeno 'n' nuovi elementi
     *
     * @param num il numero di nuovi elementi per cui fare spazio
     */
    default void Grow(Natural num) {
        long newRequiredSize = Size().ToLong() + num.ToLong();
        long newCapacity = Math.round(newRequiredSize * GROW_FACTOR);


        if (newCapacity == 0) {
            newCapacity = 1;
        }

        if (newCapacity > Capacity().ToLong()) {
            Realloc(Natural.Of(newCapacity));
        }
    }

    /**
     * Riduce la capacità del contenitore
     */
    default void Shrink() {
        long newCap = Math.round(Capacity().ToLong() / SHRINK_FACTOR);
        long currentSize = Size().ToLong();

        if (newCap < currentSize) {
            newCap = currentSize;
        }

        if (newCap < Capacity().ToLong()) {
            Realloc(Natural.Of(newCap));
        }
    }

    /* ************************************************************************ */
    /* Override specific member functions from Container                        */
    /* ************************************************************************ */

    @Override
    default Natural Size(){
        return Capacity();
    }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */


    default void Clear(){
        Realloc(Natural.ZERO);
    }

}

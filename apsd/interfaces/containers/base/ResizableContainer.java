package apsd.interfaces.containers.base;

import apsd.classes.utilities.Natural;

/** Interface: ReallocableContainer che è espandibile e riducibile. */
public interface ResizableContainer extends ReallocableContainer{

  double THRESHOLD_FACTOR = 2.0; // Must be strictly greater than 1.

    /**
     * Espande il contenitore aggiungendo 'n' elementi
     * @param n il numero di elementi da aggiungere
     */
    void Expand(Natural n);

    /**
     * Espande il contenitore aggiungendo 1 elemento.
     */
    default void Expand() {
        Expand(Natural.ONE);
    }

    /**
     * Riduce il contenitore rimuovendo 'n' elementi
     * @param n il numero di elementi da rimuovere.
     */
    void Reduce(Natural n);

    /**
     * Riduce il contenitore rimuovendo 1 elemento.
     */
    default void Reduce() {
        Reduce(Natural.ONE);
    }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  @Override
  Natural Size();

  /* ************************************************************************ */
  /* Override specific member functions from ReallocableContainer             */
  /* ************************************************************************ */

    @Override
    default void Grow(Natural num) {
        long newRequiredSize = Size().ToLong() + num.ToLong();

        if (Capacity().ToLong() < Math.round(newRequiredSize * THRESHOLD_FACTOR)) {
            ReallocableContainer.super.Grow(num);
        }
    }

    /**
     * Override di Shink aggiungendo THRESHOLD_FACTOR all'equazione
     */
    @Override
    default void Shrink() {
        if ((long) (THRESHOLD_FACTOR * SHRINK_FACTOR * Size().ToLong()) <= Capacity().ToLong()) {
            ReallocableContainer.super.Shrink();
        }
    }

}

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
     * @param n il numero di elementi da rimuovere
     */
    void Reduce(Natural n);

    /**
     * Riduce il contenitore rimuovendo 1 elemento
     */
    default void Reduce() {
        Reduce(Natural.ONE);
    }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

    @Override
    Natural Size(); // Rendiamo abstract

  /* ************************************************************************ */
  /* Override specific member functions from ReallocableContainer             */
  /* ************************************************************************ */

    /**
     * Override di "Grow()" di {@link ReallocableContainer} con THRESHOLD_FACTOR
     *
     * @param num il numero di nuovi elementi per cui fare spazio
     */
    @Override
    default void Grow(Natural num) {
        long currentCapacity = Capacity().ToLong();
        long newRequiredSize = Size().ToLong() + num.ToLong();

        // Calcola il limite di capacità usando Math.ceil() per arrotondare sempre per eccesso
        long thresholdCapacity = (long) Math.ceil(newRequiredSize * THRESHOLD_FACTOR);

        // Controlla se la capacità fisica attuale è insufficiente rispetto alla soglia calcolata
        if (currentCapacity < thresholdCapacity) {
            // Se siamo al di sotto della soglia, chiamiamo la crescita effettiva (super.Grow)
            ReallocableContainer.super.Grow(num);
        }
    }

    @Override
    default void Shrink() {
        long currentCapacity = Capacity().ToLong();
        long currentSize = Size().ToLong();

        long minCapacityRequired = (long) Math.ceil(currentSize / THRESHOLD_FACTOR);

        // Condizione: Se la capacità attuale è significativamente superiore al necessario,
        // allora chiamiamo la riduzione.
        if (currentCapacity > minCapacityRequired) {
            // La capacità è troppo grande rispetto alla dimensione, deleghiamo la riduzione.
            ReallocableContainer.super.Shrink();
        }
    }
}

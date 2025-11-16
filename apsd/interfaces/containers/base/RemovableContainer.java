package apsd.interfaces.containers.base;

import apsd.classes.utilities.Box;

/** Interface: Container con supporto alla rimozione di un dato. */
public interface RemovableContainer<Data> extends Container {
    /**
     * Rimuove un dato dal contenitore.
     * Se il dato è presente più volte, ne rimuove solo una occorrenza.
     * @param element il dato da rimuovere.
     * @return true se la rimozione ha avuto successo (e il contenitore è cambiato), false altrimenti.
     */
    boolean  Remove(Data element);

    /**
     * Rimuove tutti i dati presenti in un altro contenitore traversabile.
     * Il contenitore 'otherContainer' viene attraversato dall'inizio alla fine.
     * @param otherContainer il contenitore traversabile contenente i dati da rimuovere.
     * @return true se almeno una rimozione ha avuto successo (e il contenitore è cambiato), false altrimenti.
     */
    default boolean RemoveAll(TraversableContainer<Data> otherContainer){
        final Box<Boolean> changed = new Box<>(false);  //****USO BOX

        if (otherContainer != null) {
            otherContainer.TraverseForward(dat -> {
                if (this.Remove(dat)) {
                    changed.Set(true); // Cambiamento
                }
                return false; // Continua l'attraversamento
            });
        }
        return changed.Get(); // Restituisce se c'è stato un cambiamento
    }

    /**
     * Rimuove alcuni dati (almeno uno) presenti in un altro contenitore traversabile.
     * Il contenitore 'otherContainer' viene attraversato dall'inizio alla fine.
     * @param otherContainer il contenitore traversabile contenente i dati da rimuovere.
     * @return true se almeno una rimozione ha avuto successo (e il contenitore è cambiato), false altrimenti.
     */
    default boolean RemoveSome(TraversableContainer<Data> otherContainer){
        if (otherContainer == null) {
            return false;
        }
        return otherContainer.TraverseForward(this::Remove);
    }

}

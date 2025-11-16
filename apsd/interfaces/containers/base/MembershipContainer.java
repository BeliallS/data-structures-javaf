package apsd.interfaces.containers.base;

/** Interface: Container con supporto alla verifica di appartenenza. */
public interface MembershipContainer<Data> extends Container{

    /**
     * Verifica se un dato è presente nel contenitore.
     * @param dat il dato da cercare.
     * @return true se il dato è presente, false altrimenti.
     */
    boolean Exists(Data dat);

}

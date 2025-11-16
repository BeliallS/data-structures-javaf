package apsd.classes.containers.collections.abstractcollections;

import apsd.classes.containers.collections.abstractcollections.bases.WSetBase;
import apsd.classes.containers.collections.concretecollections.VList;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.Chain;
import apsd.classes.containers.collections.abstractcollections.bases.WSetBase;

/** Object: Wrapper set implementation via chain. */
public class WSet<Data> extends WSetBase<Data, Chain<Data>> {

    public WSet(){
        super();
    }

    public WSet(Chain<Data> chn){
        super(); // Chiama super(), che chiama ChainAlloc() (creando un VList)
        if (chn == null) {
            throw new NullPointerException("Chain cannot be null");
        }
        this.chn = chn; // ...ma poi lo sovrascrive con la Chain fornita.
    }

    /**
     * (VERDE) Costruttore da TraversableContainer.
     * Chiama super(con), che (via WSetBase) chiama this() -> ChainAlloc(),
     * e poi popola il chn.
     */
    public WSet(TraversableContainer<Data> con) {
        super(con);
    }

    public WSet(Chain<Data> chn, TraversableContainer<Data> con) {
        this(chn); // Chiama il costruttore wrapper (imposta this.chn = chn)
        if (con != null) {
            // Popola la chain fornita (InsertAll è ereditato da WSetBase)
            InsertAll(con);
        }
    }


    @Override
    protected void ChainAlloc() { chn = new VList<>(); }

    @Override
    public boolean Insert(Data element) {
        // 1. Controlla l'esistenza (Exists() è ereditato da WSetBase -> chn.Exists())
        if (Exists(element)) {
            return false; // Elemento già presente, non inserire
        }
        // 2. Se non esiste, inserisci (Insert() è ereditato da WSetBase -> chn.Insert())
        return chn.Insert(element); // Sarà VList.Insert() -> true
    }


}

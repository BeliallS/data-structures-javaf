package apsd.classes.containers.collections.abstractcollections;

import apsd.classes.containers.collections.abstractcollections.bases.WOrderedSetBase;
import apsd.classes.containers.collections.concretecollections.VSortedChain;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.SortedChain;

/** Object: Wrapper ordered set implementation via ordered chain. */
public class WOrderedSet<Data extends Comparable<? super Data>> extends WOrderedSetBase<Data, SortedChain<Data>> {

    public WOrderedSet() {
        super();
    }

    public WOrderedSet(SortedChain<Data> chn) {
        super(); // Chiama super() -> ChainAlloc() (crea un VSortedChain)
        if (chn == null) {
            throw new NullPointerException("SortedChain cannot be null");
        }
        this.chn = chn; // ...ma poi lo sovrascrive con la Chain fornita.
    }


    public WOrderedSet(TraversableContainer<Data> con) {
        super(con);
    }


    public WOrderedSet(SortedChain<Data> chn, TraversableContainer<Data> con) {
        this(chn); // Chiama il costruttore wrapper (imposta this.chn = chn)
        if (con != null) {
            // Popola la chain fornita (InsertAll è ereditato da WSetBase -> WOrderedSetBase)
            InsertAll(con);
        }
    }


    /**
     * (BLU - Implementazione del factory method astratto)
     * Specifica che il 'chn' di default deve essere una VSortedChain
     * (la nostra implementazione di SortedChain basata su Vettore O(log N)).
     */
    @Override
    protected void ChainAlloc() {
        chn = new VSortedChain<>();
    }

}
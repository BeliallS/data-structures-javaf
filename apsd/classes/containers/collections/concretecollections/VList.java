package apsd.classes.containers.collections.concretecollections;


import apsd.classes.containers.collections.concretecollections.bases.VChainBase;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.List;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.containers.sequences.DynVector;
import apsd.interfaces.containers.sequences.MutableSequence;

/** Object: Concrete list implementation on (dynamic circular) vector. */
public class VList<Data> extends VChainBase<Data>  implements List<Data>{

    public VList(){
        super(new apsd.classes.containers.sequences.DynVector<>());
    }

    public VList(TraversableContainer<Data> con) {
        this(); // Chiama il costruttore di default (crea vec)
        if (con != null) {
            // L'interfaccia List implementa Insert(dat) (BLU)
            // mappandolo a InsertAt(dat, Size()).
            // InsertAt() è ancora astratto (NERO), quindi
            // questo funzionerà solo quando implementeremo InsertAt.
            con.TraverseForward(dat -> {
                this.Insert(dat); // Delega a List.super.Insert(dat)
                return false; // Continua
            });
        }
    }

    protected VList(DynVector<Data> vec){
        super(vec);
    }

    @Override
    protected VChainBase<Data> NewChain(DynVector<Data> vec) {
        return new VList<>(vec);
    }

  /* ************************************************************************ */
  /* Override specific member functions from MutableIterableContainer         */
  /* ************************************************************************ */

    @Override
    public MutableForwardIterator<Data> FIterator(){
        return vec.FIterator();
    }

    @Override
    public MutableBackwardIterator<Data> BIterator(){
        return vec.BIterator();
    }

  /* ************************************************************************ */
  /* Override specific member functions from MutableSequence                  */
  /* ************************************************************************ */

    @Override
    public void SetAt(Data element, Natural position) throws IndexOutOfBoundsException {
        vec.SetAt(element, position);
    }

    @Override
    public MutableSequence<Data> SubSequence(Natural from, Natural to) {
        return (MutableSequence<Data>) super.SubSequence(from, to);
    }

  /* ************************************************************************ */
  /* Override specific member functions from InsertableAtSequence             */
  /* ************************************************************************ */

    @Override
    public void InsertAt(Data element, Natural position) throws IndexOutOfBoundsException {
        vec.InsertAt(element, position);
    }

}

package apsd.classes.containers.collections.concretecollections.bases;

import apsd.classes.containers.sequences.DynCircularVector;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.Chain;
import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.containers.sequences.DynVector;
import apsd.interfaces.containers.sequences.Sequence;
import apsd.interfaces.traits.Predicate;

/** Object: Abstract list base implementation on (dynamic circular) vector. */
abstract public class VChainBase<Data> implements Chain<Data> {

    protected final DynVector<Data> vec;

    protected VChainBase(DynVector<Data> vectorInstance) {
        if (vectorInstance == null) {
            throw new NullPointerException("Internal vector cannot be null.");
        }
        this.vec = vectorInstance;
    }

    protected abstract VChainBase<Data> NewChain(DynVector<Data> vec);

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

    @Override
    public Natural Size() {
        return vec.Size();
    }

    /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

    @Override
    public void Clear() {
        vec.Clear();
    }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableContainer               */
  /* ************************************************************************ */

    @Override
    public boolean Remove(Data dat) {
        // 1. vec.Search(dat) è ereditato da Sequence
        Natural pos = vec.Search(dat);

        // 2. Search() restituisce Size() se non trova l'elemento
        if (pos.compareTo(vec.Size()) < 0) {
            // 3. Trovato. Rimuovi per indice.
            vec.AtNRemove(pos);
            return true; // Rimozione avvenuta
        }
        return false; // Elemento non trovato
    }

  /* ************************************************************************ */
  /* Override specific member functions from IterableContainer                */
  /* ************************************************************************ */

    @Override
    public ForwardIterator<Data> FIterator() {
        return vec.FIterator();
    }


    @Override
    public BackwardIterator<Data> BIterator() {
        return vec.BIterator();
    }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

    @Override
    public Sequence<Data> SubSequence(Natural from, Natural to) {
        // 1. Delega la creazione del sotto-vettore a 'vec'
        //    vec.SubVector() (in DynVector.java) chiama SubSequence
        //    e restituisce un nuovo DynVector.
        DynVector<Data> subVec = vec.SubVector(from, to);

        // 2. Usa la factory per "impacchettare" il nuovo vettore
        return NewChain(subVec);
    }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableAtSequence              */
  /* ************************************************************************ */

    @Override
    public Data AtNRemove(Natural position) throws IndexOutOfBoundsException {
        return vec.AtNRemove(position);
    }

  /* ************************************************************************ */
  /* Override specific member functions from Collection                       */
  /* ************************************************************************ */

    @Override
    public boolean Filter(Predicate<Data> fun) {
        if (fun == null) return false;

        long oldSize = vec.Size().ToLong();
        Natural i = new Natural(0L);

        while (i.ToLong() < vec.Size().ToLong()) {
            Data dat = GetAt(i);

            if (fun.Apply(dat)) {
                i = i.Increment();
            } else {
                vec.AtNRemove(i);
            }
        }

        return (vec.Size().ToLong() != oldSize);
    }

}

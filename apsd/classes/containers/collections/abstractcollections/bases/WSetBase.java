package apsd.classes.containers.collections.abstractcollections.bases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.Chain;
import apsd.interfaces.containers.collections.Set;
import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.traits.Predicate;

/** Object: Abstract wrapper set base implementation via chain. */
abstract public class WSetBase<Data, Chn extends Chain<Data>> implements Set<Data> {

    protected Chn chn;

    public WSetBase() {
        ChainAlloc();
    }

    public WSetBase(TraversableContainer<Data> con) {
        this(); // Chiama il costruttore di default (che chiama ChainAlloc())
        if (con != null) {
            // Usiamo InsertAll (BLU/VERDE, ereditato da Set -> Collection -> InsertableContainer).
            // InsertAll chiamerà il nostro futuro 'Insert(dat)' (che delegherà a 'chn.Insert(dat)').
            InsertAll(con);
        }
    }

    protected abstract void ChainAlloc();

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

    @Override
    public Natural Size() {
        return chn.Size();
    }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

    @Override
    public void Clear() {
        chn.Clear();
    }

  /* ************************************************************************ */
  /* Override specific member functions from InsertableContainer              */
  /* ************************************************************************ */

    @Override
    public boolean Insert(Data element) {
        if (Exists(element)) {
            return false;
        }
        return chn.Insert(element);
    }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableContainer               */
  /* ************************************************************************ */

    @Override
    public boolean Remove(Data element) {
        return chn.Remove(element);
    }

  /* ************************************************************************ */
  /* Override specific member functions from IterableContainer                */
  /* ************************************************************************ */

    @Override
    public ForwardIterator<Data> FIterator() {
        return chn.FIterator();
    }

    @Override
    public BackwardIterator<Data> BIterator() {
        return chn.BIterator();
    }

  /* ************************************************************************ */
  /* Override specific member functions from Collection                       */
  /* ************************************************************************ */

    @Override
    public boolean Filter(Predicate<Data> fun) {
        return chn.Filter(fun);
    }

  /* ************************************************************************ */
  /* Override specific member functions from Set                              */
  /* ************************************************************************ */

    @Override
    public void Intersection(Set<Data> otherSet) {
        // Delega all'implementazione 'default' (VERDE) di Set.
        // Questa chiama il nostro 'Filter' (che delega a 'chn.Filter').
        Set.super.Intersection(otherSet);
    }

}

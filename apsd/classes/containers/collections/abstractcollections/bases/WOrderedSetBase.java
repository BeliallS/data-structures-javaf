package apsd.classes.containers.collections.abstractcollections.bases;

import apsd.interfaces.containers.base.IterableContainer;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.OrderedSet;
import apsd.interfaces.containers.collections.SortedChain;

/** Object: Abstract wrapper set base implementation via chain. */
abstract public class WOrderedSetBase<Data extends Comparable<? super Data>, Chn extends SortedChain<Data>> extends WSetBase<Data, Chn> implements OrderedSet<Data> {

    public WOrderedSetBase() {
        super();
    }

    public WOrderedSetBase(TraversableContainer<Data> con) {
        super(con);
    }


    /* ************************************************************************ */
  /* Override specific member functions from IterableContainer                */
  /* ************************************************************************ */

    @Override
    public boolean IsEqual(IterableContainer<Data> other) {
        return chn.IsEqual(other);
    }

  /* ************************************************************************ */
  /* Override specific member functions from OrderedSet                       */
  /* ************************************************************************ */

    @Override
    public Data Min(){
        return chn.Min();
    }

    /**
     * (BLU - Override) Delega al 'chn' (SortedChain) interno.
     */
    @Override
    public void RemoveMin(){
        chn.RemoveMin();
    }

    /**
     * (BLU - Override) Delega al 'chn' (SortedChain) interno.
     */
    @Override
    public Data MinNRemove(){
        return chn.MinNRemove();
    }

    /**
     * (BLU - Override) Delega al 'chn' (SortedChain) interno.
     */
    @Override
    public Data Max(){
        return chn.Max();
    }

    /**
     * (BLU - Override) Delega al 'chn' (SortedChain) interno.
     */
    @Override
    public void RemoveMax() {
        chn.RemoveMax();
    }

    /**
     * (BLU - Override) Delega al 'chn' (SortedChain) interno.
     */
    @Override
    public Data MaxNRemove() {
        return chn.MaxNRemove();
    }

    /**
     * (BLU - Override) Delega al 'chn' (SortedChain) interno.
     */
    @Override
    public Data Predecessor(Data dat) {
        return chn.Predecessor(dat);
    }

    /**
     * (BLU - Override) Delega al 'chn' (SortedChain) interno.
     */
    @Override
    public void RemovePredecessor(Data dat) {
        chn.RemovePredecessor(dat);
    }

    /**
     * (BLU - Override) Delega al 'chn' (SortedChain) interno.
     */
    @Override
    public Data PredecessorNRemove(Data dat) {
        return chn.PredecessorNRemove(dat);
    }

    /**
     * (BLU - Override) Delega al 'chn' (SortedChain) interno.
     */
    @Override
    public Data Successor(Data dat) {
        return chn.Successor(dat);
    }

    /**
     * (BLU - Override) Delega al 'chn' (SortedChain) interno.
     */
    @Override
    public void RemoveSuccessor(Data dat) {
        chn.RemoveSuccessor(dat);
    }

    /**
     * (BLU - Override) Delega al 'chn' (SortedChain) interno.
     */
    @Override
    public Data SuccessorNRemove(Data dat) {
        return chn.SuccessorNRemove(dat);
    }



}

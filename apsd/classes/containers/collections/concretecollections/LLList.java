package apsd.classes.containers.collections.concretecollections;

import apsd.classes.containers.collections.concretecollections.bases.LLChainBase;
import apsd.classes.containers.collections.concretecollections.bases.LLNode;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.List;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.containers.sequences.MutableSequence;
import apsd.interfaces.containers.sequences.Sequence;



/** Object: Concrete list implementation on linked-list. */
public class LLList<Data> extends LLChainBase<Data> implements List<Data> {

    public LLList(){}

    public LLList(TraversableContainer<Data> con){
        super(con);
    }

    protected LLList(long size, LLNode<Data> head, LLNode<Data> tail){
        super(size, head, tail);
    }

    @Override
    protected LLChainBase<Data> NewChain(long size, LLNode<Data> head, LLNode<Data> tail){
        return new LLList<>(size, head, tail);
    }

  /* ************************************************************************ */
  /* Override specific member functions from MutableIterableContainer         */
  /* ************************************************************************ */

    @Override
    public MutableForwardIterator<Data> FIterator(){
        return new ListFIterator();
    }

    @Override
    public MutableBackwardIterator<Data> BIterator(){
        return new ListBIterator();
    }

  /* ************************************************************************ */
  /* Override specific member functions from MutableSequence                  */
  /* ************************************************************************ */

    @Override
    public void SetFirst(Data dat){
        if(dat == null) return;
        if(headref.IsNull()) throw new IndexOutOfBoundsException("NO FIRST ELEMENT");
        headref.Get().Set(dat);
    }

    @Override
    public void SetLast(Data dat){
        if(dat == null) return;
        if(tailref.IsNull()) throw new IndexOutOfBoundsException("NO LAST ELEMENT");
        tailref.Get().Set(dat);
    }

    @Override
    public void SetAt(Data dat, Natural pos){
        if(dat == null) return;
        List.super.SetAt(dat, pos);
    }

    @Override
    public MutableSequence<Data> SubSequence(Natural from, Natural to){
        return (MutableSequence<Data>) super.SubSequence(from, to);
    }

  /* ************************************************************************ */
  /* Override specific member functions from InsertableAtSequence             */
  /* ************************************************************************ */

    @Override
    public void InsertAt(Data dat, Natural pos){
        if(dat == null) return;
        if(pos == null) throw new NullPointerException("Natural number is null");
        long idx = pos.ToLong();
        if(idx > Size().ToLong())throw new IndexOutOfBoundsException("IOOBE: " + idx);
        if(idx == Size().ToLong()){
            InsertLast(dat);
        } else {
            ForwardIterator<Box<LLNode<Data>>> iter = FRefIterator();
            iter.Next(Natural.Of(idx));
            Box<LLNode<Data>> curr = iter.GetCurrent();
            curr.Set(new LLNode<>(dat, curr.Get()));
            size.Increment();
        }
    }

    @Override
    public void InsertFirst(Data dat){
        if(dat == null) return;
        LLNode<Data> newnode = new LLNode<>(dat, headref.Get());
        headref.Set(newnode);
        if(tailref.IsNull()) {
            tailref.Set(newnode);
        }
        size.Increment();
    }

    @Override
    public void InsertLast(Data dat){
        if(dat == null) return;
        LLNode<Data> newnode = new LLNode<>(dat, null);
        if(tailref.IsNull()){
            headref.Set(newnode);
        } else {
            tailref.Get().SetNext(newnode);
        }
        tailref.Set(newnode);
        size.Increment();
    }
}

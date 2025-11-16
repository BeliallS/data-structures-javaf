package apsd.classes.containers.collections.concretecollections;

import apsd.classes.containers.collections.concretecollections.bases.LLChainBase;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.SortedChain;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.classes.containers.collections.concretecollections.bases.LLNode;

import java.util.Objects;

/**
 * Implementazione concreta di una catena ordinata basata su una lista concatenata.
 *
 * @param <Data> Il tipo di dati, che deve essere comparabile.
 */
public class LLSortedChain<Data extends Comparable<? super Data>> extends LLChainBase<Data> implements SortedChain<Data> {

    public LLSortedChain(){}

    public LLSortedChain(LLSortedChain<Data> chn){ super(chn);}

    public LLSortedChain(TraversableContainer<Data> con){ super(con);}

    protected LLSortedChain(long size, LLNode<Data> head, LLNode<Data> tail){
        super(size, head, tail);
    }

    @Override
    protected LLChainBase<Data> NewChain(long size, LLNode<Data> head, LLNode<Data> tail){
        return new LLSortedChain<>(size, head, tail);
    }

    /**
     * Trova il predecessore di un dato valore.
     * @param dat Il valore di cui trovare il predecessore.
     * @return Il nodo predecessore.
     */
    protected LLNode<Data> PredFind(Data dat) {
        if (dat == null) return null;
        Box<LLNode<Data>> curr = headref;
        long len = size.ToLong();
        LLNode<Data> prd = null;
        while (len > 0) {
            long newlen = (len - 1) / 2;
            Box<LLNode<Data>> nxt = curr;
            for (long idx = 0; idx < newlen; idx++, nxt = nxt.Get().GetNext()) {
            }
            if (nxt.Get().Get().compareTo(dat) < 0) {
                prd = nxt.Get();
                curr = nxt.Get().GetNext();
                len = len - newlen - 1;
            } else {
                len = newlen;
            }
        }
        return prd;
    }

    protected LLNode<Data> PredPredFind(Data dat){
        if(dat == null) return null;
        ForwardIterator<Box<LLNode<Data>>> iter = FRefIterator();
        long len = size.ToLong();
        LLNode<Data> prdprd = null;
        while(len > 1){
            long newlen = len / 2;
            ForwardIterator<Box<LLNode<Data>>> nxt = new ListFRefIterator((ListFRefIterator) iter);
            nxt.Next(Natural.Of(newlen  - 1));
            LLNode<Data> tmp = nxt.GetCurrent().Get();
            nxt.Next();
            if(nxt.GetCurrent().Get().Get().compareTo(dat) < 0){
                prdprd = tmp;
                iter = nxt;
                len = len - newlen;
            } else {
                len = newlen;
            }
        }
        return prdprd;
    }

    protected LLNode<Data> PredSuccFind(Data dat){
        if(dat == null) return null;
        ForwardIterator<Box<LLNode<Data>>> iter = FRefIterator();
        long len = size.ToLong();
        LLNode<Data> prdsucc = null;
        while(len > 0){
            long newlen = len / 2;
            ForwardIterator<Box<LLNode<Data>>> nxt = new ListFRefIterator((ListFRefIterator) iter);
            nxt.Next(Natural.Of(newlen));
            LLNode<Data> prb = nxt.GetCurrent().Get();
            if(prb.Get().compareTo(dat) <= 0){
                prdsucc = prb;
                nxt.Next();
                iter = nxt;
                len = len - newlen - 1;
            } else {
                len = newlen;
            }
        }
        return prdsucc;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean Insert(Data dat){
        if(dat == null) return false;
        LLNode<Data> prd = PredFind(dat);
        Box<LLNode<Data>> curr = (prd == null) ? headref : prd.GetNext();
        LLNode<Data> node = curr.Get();

        LLNode<Data> newnode = new LLNode<>(dat, node);
        curr.Set(newnode);
        if (tailref.Get() == prd) {
            tailref.Set(newnode);
        }

        size.Increment();
        return true;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean Remove(Data dat){
        if(dat == null) return false;
        LLNode<Data> prd = PredFind(dat);
        Box<LLNode<Data>> curr = (prd == null) ? headref : prd.GetNext();
        LLNode<Data> node = curr.Get();
        if(node != null && node.Get().equals(dat)){
            curr.Set(node.GetNext().Get());
            if(tailref.Get() == node){
                tailref.Set(prd);
            }
            size.Decrement();
            return true;
        } else {
            return false;
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Natural Search(Data dat) {
        if (dat == null) return null;
        Box<LLNode<Data>> curr = headref;
        long len = size.ToLong();
        long pos = 0;
        while (len > 0) {
            len = len / 2;
            Box<LLNode<Data>> nxt = curr;
            for (long idx = 0; idx < len; idx++, nxt = nxt.Get().GetNext()) {
            }
            Data elem = nxt.Get().Get();
            if (elem.compareTo(dat) < 0) {
                curr = nxt;
                pos += len;
            }
        }
        return  null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Natural SearchPredecessor(Data dat) {
        if (dat == null) return null;
        Box<LLNode<Data>> curr = headref;
        long len = size.ToLong();
        long num = -1;
        while (len > 0) {
            long newlen = (len - 1) / 2;
            Box<LLNode<Data>> nxt = curr;
            for (long idx = 0; idx < newlen; idx++, nxt = nxt.Get().GetNext()) {}
            if (nxt.Get().Get().compareTo(dat) < 0) {
                curr = nxt.Get().GetNext();
                len = len - newlen - 1;
                num += newlen + 1;
            } else {
                len = newlen;
            }
        }
        return (num == -1) ? null : Natural.Of(num);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Natural SearchSuccessor(Data dat) {
        if (dat == null) return null;
        Box<LLNode<Data>> curr = headref;
        long len = size.ToLong();
        long num = len;
        while (len > 0) {
            long newlen = (len - 1) / 2;
            Box<LLNode<Data>> nxt = curr;
            for (long idx = 0; idx < newlen; idx++, nxt = nxt.Get().GetNext()) {
            }
            if (nxt.Get().Get().compareTo(dat) <= 0) {
                curr = nxt.Get().GetNext();
                len = len - newlen - 1;
            } else {
                len = newlen;
                num -= newlen + 1;
            }
        }
        return (num == size.ToLong()) ? null : Natural.Of(num);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Data Predecessor(Data dat){
        LLNode<Data> prd = PredFind(dat);
        return (prd == null) ? null : prd.Get();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void RemovePredecessor(Data dat) {
        PredecessorNRemove(dat);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Data PredecessorNRemove(Data dat){
        if(dat == null) return null;
        LLNode<Data> prd = PredPredFind(dat);
        Box<LLNode<Data>> curr = (prd == null) ? headref : prd.GetNext();
        LLNode<Data> node = curr.Get();
        Data elem = node.Get();
        if(elem.compareTo(dat) >= 0) return null;
        curr.Set(node.GetNext().Get());
        if (tailref.Get() == null) {
            tailref.Set(prd);
        }
        size.Decrement();
        return elem;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Data Successor(Data dat){
        if(dat == null) return null;
        LLNode<Data> prd = PredSuccFind(dat);

        if (prd == null) {
            return headref.IsNull() ? null : headref.Get().Get();
        }

        Box<LLNode<Data>> nextBox = prd.GetNext();
        return nextBox.IsNull() ? null : nextBox.Get().Get();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void RemoveSuccessor(Data dat) {
        SuccessorNRemove(dat);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Data SuccessorNRemove(Data dat){
        if(dat == null) return null;

        LLNode<Data> prd = PredSuccFind(dat);

        Box<LLNode<Data>> curr = (prd == null) ? headref : prd.GetNext();

        if (curr.IsNull()) {
            return null;
        }

        LLNode<Data> node = curr.Get();
        Data elem = node.Get();

        curr.Set(node.GetNext().Get());

        if (tailref.Get() == node) {
            tailref.Set(prd);
        }

        size.Decrement();

        return elem;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean InsertIfAbsent(Data dat){
        if(dat == null) return false;
        LLNode<Data> prd = PredFind(dat);
        Box<LLNode<Data>> curr = (prd == null) ? headref : prd.GetNext();
        LLNode<Data> node = curr.Get();
        if(node !=null && node.Get().equals(dat)){
            return false;
        } else {
            LLNode<Data> newnode = new LLNode<>(dat, node);
            curr.Set(newnode);
            if (tailref.Get() == prd) {
                tailref.Set(newnode);
            }
            size.Increment();
            return true;
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void RemoveOccurrences(Data dat){
        if(dat == null) return;
        LLNode<Data> prd = PredFind(dat);
        Box<LLNode<Data>> curr = (prd == null) ? headref : prd.GetNext();
        LLNode<Data> node = curr.Get();
        while(node != null && node.Get().compareTo(dat) == 0){
            curr.Set(node.GetNext().Get());
            if(tailref.Get() == node){
                tailref.Set(prd);
            }
            size.Decrement();
            prd = node;
            curr = node.GetNext();
            node = curr.Get();
        }
    }
}

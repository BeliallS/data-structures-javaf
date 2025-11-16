package apsd.classes.containers.collections.concretecollections;

import apsd.classes.containers.collections.concretecollections.bases.LLChainBase;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.SortedChain;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.classes.containers.collections.concretecollections.bases.LLNode;

import java.util.Objects;

/** Object: Concrete sorted chain implementation on linked-list. */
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

  /* ************************************************************************ */
  /* Specific member functions of LLSortedChain                               */
  /* ************************************************************************ */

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

  /* ************************************************************************ */
  /* Override specific member functions from InsertableContainer              */
  /* ************************************************************************ */

    @Override
    public boolean Insert(Data dat){
        if(dat == null) return false;
        LLNode<Data> prd = PredFind(dat); // Trova il predecessore
        Box<LLNode<Data>> curr = (prd == null) ? headref : prd.GetNext();
        LLNode<Data> node = curr.Get();

        // *** CORREZIONE: RIMOSSO il controllo duplicati (logica Set) ***
        // if (node != null && node.Get() != null && Objects.equals(node.Get(), dat)) {
        //     return false; // Il test NON vuole questo
        // }

        // Inserisci (anche se è un duplicato)
        LLNode<Data> newnode = new LLNode<>(dat, node);
        curr.Set(newnode);
        if (tailref.Get() == prd) {
            tailref.Set(newnode);
        }

        // *** CORREZIONE 2: Bug Immutabilità (Size() -> size) ***
        size.Increment();   // <-- Riga Corretta
        return true;
    }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableContainer               */
  /* ************************************************************************ */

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

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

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

  /* ************************************************************************ */
  /* Override specific member functions from SortedSequence                   */
  /* ************************************************************************ */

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

  /* ************************************************************************ */
  /* Override specific member functions from OrderedSet                       */
  /* ************************************************************************ */

    @Override
    public Data Predecessor(Data dat){
        LLNode<Data> prd = PredFind(dat);
        return (prd == null) ? null : prd.Get();
    }

    @Override
    public void RemovePredecessor(Data dat) {
        PredecessorNRemove(dat);
    }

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

    @Override
    public Data Successor(Data dat){
        if(dat == null) return null;
        LLNode<Data> prd = PredSuccFind(dat);

        if (prd == null) {
            // 'dat' è più piccolo del primo elemento (o la lista è vuota)
            // Il successore è il primo elemento.
            return headref.IsNull() ? null : headref.Get().Get();
        }

        // Il successore è il nodo *dopo* prd
        Box<LLNode<Data>> nextBox = prd.GetNext();
        return nextBox.IsNull() ? null : nextBox.Get().Get();
    }

    @Override
    public void RemoveSuccessor(Data dat) {
        // Segue lo stesso pattern di RemovePredecessor
        SuccessorNRemove(dat);
    }

    @Override
    public Data SuccessorNRemove(Data dat){
        if(dat == null) return null;

        // 1. Trova l'ultimo nodo <= dat
        LLNode<Data> prd = PredSuccFind(dat);

        // 2. Ottieni il riferimento (Box) al successore
        //    Se prd è null, il successore è 'headref'
        //    Altrimenti, è 'prd.GetNext()'
        Box<LLNode<Data>> curr = (prd == null) ? headref : prd.GetNext();

        if (curr.IsNull()) {
            // Non c'è un successore (dat era >= tail)
            return null;
        }

        // 3. Salva il nodo successore e i suoi dati
        LLNode<Data> node = curr.Get(); // Il nodo successore da rimuovere
        Data elem = node.Get();       // I dati da restituire

        // 4. Sgancia il nodo (modifica headref o prd.GetNext())
        curr.Set(node.GetNext().Get());

        // 5. Aggiorna 'tailref' se abbiamo rimosso la coda
        if (tailref.Get() == node) {
            tailref.Set(prd); // Il nuovo tail è 'prd'
        }

        // 6. Aggiorna la dimensione (usando il campo mutabile, come in Remove)
        size.Decrement();

        return elem;
    }

  /* ************************************************************************ */
  /* Override specific member functions from Chain                            */
  /* ************************************************************************ */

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

package apsd.classes.containers.collections.concretecollections.bases;

import apsd.classes.containers.sequences.Vector;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.MutableNatural;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.Chain;
import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.containers.sequences.Sequence;
import apsd.interfaces.traits.Predicate;


/** Object: Abstract chain base implementation on linked-list. */
abstract public class LLChainBase<Data> implements Chain<Data> {

    protected final MutableNatural size = new MutableNatural();
    protected final Box<LLNode<Data>> headref = new Box<>();
    protected final Box<LLNode<Data>> tailref = new Box<>();

    public LLChainBase() {}

    public LLChainBase(TraversableContainer<Data> con) {
        con.TraverseForward(dat -> {
            Insert(dat);
            return false;
        });
    }

    protected LLChainBase(long size, LLNode<Data> head, LLNode<Data> tail){
        this.size.Assign(size);
        headref.Set(head);
        tailref.Set(tail);
    }

    protected abstract LLChainBase<Data> NewChain(long size, LLNode<Data> head, LLNode<Data> tail);

    protected class ListFRefIterator implements ForwardIterator<Box<LLNode<Data>>>{
        protected Box<LLNode<Data>> curr = headref;

        public ListFRefIterator(){
        }

        public ListFRefIterator(ListFRefIterator iter){
            curr = iter.curr;
        }

        @Override
        public boolean IsValid(){ return !curr.IsNull(); }

        @Override
        public void Reset(){ curr = headref; }

        @Override
        public Box<LLNode<Data>> GetCurrent(){
            if(!IsValid()) throw new IllegalArgumentException("Iterator terminated");
            return curr;
        }

        @Override
        public void Next(){
            if(!IsValid()) throw new IllegalArgumentException("A iterator terminated");
            curr = curr.Get().GetNext();
        }

        @Override
        public  Box<LLNode<Data>> DataNNext() {
            if (!IsValid()) throw new IllegalArgumentException("Iterator terminated");
            Box<LLNode<Data>> oldcurr = curr;
            curr = curr.Get().GetNext();
            return oldcurr;
        }

    }

    protected ForwardIterator<Box<LLNode<Data>>> FRefIterator() {
        return new ListFRefIterator();
    }

    protected class ListBRefIterator implements BackwardIterator<Box<LLNode<Data>>>{
        protected final Vector<Box<LLNode<Data>>> refs;
        protected long index;

        public ListBRefIterator() {
            long listSize = LLChainBase.this.size.ToLong();
            refs = new Vector<>(Natural.Of(listSize));
            ForwardIterator<Box<LLNode<Data>>> fIter = FRefIterator();
            long i = 0;
            while (fIter.IsValid()) {
                refs.SetAt(fIter.DataNNext(), Natural.Of(i));
                i++;
            }
            index = listSize - 1;
        }

        @Override
        public boolean IsValid() {
            return (index >= 0);
        }

        @Override
        public void Reset() {
            index = refs.Size().ToLong() - 1;
        }

        @Override
        public Box<LLNode<Data>> GetCurrent() {
            if (!IsValid()) {
                throw new IllegalArgumentException("Iterator terminated");
            }
            return refs.GetAt(Natural.Of(index));
        }

        @Override
        public Box<LLNode<Data>> DataNPrev() {
            Box<LLNode<Data>> dat = GetCurrent();
            index--;
            return dat;
        }
    }

    protected BackwardIterator<Box<LLNode<Data>>> BRefIterator() {
        return new ListBRefIterator();
    }


  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

    @Override
    public Natural Size() {
        return size.ToNatural();
    }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

    @Override
    public void Clear() {
        headref.Set(null);
        tailref.Set(null);
        size.Zero();
    }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableContainer               */
  /* ************************************************************************ */

    @Override
    public boolean Remove(Data dat) {
        if (dat == null) {
            return false;
        }

        final Box<LLNode<Data>> prd = new Box<>();

        return FRefIterator().ForEachForward(curr -> {
            LLNode<Data> node = curr.Get();

            if (dat.equals(node.Get())) {
                curr.Set(node.GetNext().Get());
                if (tailref.Get() == node) {
                    tailref.Set(prd.Get());
                }
                size.Decrement();
                return true;
            }
            prd.Set(node);
            return false;
        });
    }

  /* ************************************************************************ */
  /* Override specific member functions from IterableContainer                */
  /* ************************************************************************ */

    protected class ListFIterator implements MutableForwardIterator<Data> {
        protected final ForwardIterator<Box<LLNode<Data>>> iter;
        public ListFIterator(){
            iter = FRefIterator();
        }
        @Override
        public boolean IsValid() {
            return iter.IsValid();
        }

        @Override
        public void Reset() {
            iter.Reset();
        }

        /**
         * "Spacchetta" il dato: iter.GetCurrent() -> Box -> LLNode -> Data
         */
        @Override
        public Data GetCurrent() {
            // iter.GetCurrent() -> Box<LLNode<Data>>
            // .Get()           -> LLNode<Data>
            // .Get()           -> Data
            return iter.GetCurrent().Get().Get();
        }

        /**
         * "Spacchetta" il dato e avanza l'iteratore interno.
         */
        @Override
        public Data DataNNext() {
            // iter.DataNNext() -> Box<LLNode<Data>> (del nodo che stiamo lasciando)
            // .Get()          -> LLNode<Data>
            // .Get()          -> Data
            return iter.DataNNext().Get().Get();
        }

        /**
         * Modifica il dato.
         */
        @Override
        public void SetCurrent(Data dat) {
            // iter.GetCurrent() -> Box<LLNode<Data>>
            // .Get()           -> LLNode<Data>
            // .Set(dat)        -> (metodo di LLNode, che implementa MutableReference)
            iter.GetCurrent().Get().Set(dat);
        }
    }

    @Override
    public ForwardIterator<Data> FIterator(){ return new ListFIterator(); }

    protected class ListBIterator implements MutableBackwardIterator<Data> {
        protected final BackwardIterator<Box<LLNode<Data>>> iter;
        public ListBIterator(){
            iter = BRefIterator();
        }

        @Override
        public boolean IsValid() {
            return iter.IsValid();
        }

        @Override
        public void Reset() {
            iter.Reset();
        }

        @Override
        public Data GetCurrent() {
            return iter.GetCurrent().Get().Get();
        }

        @Override
        public Data DataNPrev() {
            return iter.DataNPrev().Get().Get();
        }

        @Override
        public void SetCurrent(Data dat) {
            iter.GetCurrent().Get().Set(dat);
        }

    }

    @Override
    public BackwardIterator<Data> BIterator(){ return new ListBIterator(); }


  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

    @Override
    public Sequence<Data> SubSequence(Natural from, Natural to) {
        long f = from.ToLong();
        long t = to.ToLong();
        long sizeLong = Size().ToLong(); // Ottimizzazione: leggi size una volta sola

        // 1. Controllo limiti conforme al Test (restituisce null)
        if (f > t || t >= sizeLong || f < 0) {
            return null; // Deve essere null per passare 'assertNull' nel test edgeCase
        }

        final Box<Long> idx = new Box<>(0L);
        final Box<LLNode<Data>> headlst = new Box<>();
        final Box<LLNode<Data>> taillst = new Box<>();

        TraverseForward(dat -> {
            long currentIdx = idx.Get();

            // A. Caso Stop: Abbiamo superato l'indice 'to', fermiamo la traversata.
            if (currentIdx > t) return true;

            // B. Caso "Siamo nel range [from, to]"
            if (currentIdx >= f) {
                LLNode<Data> node = new LLNode<>(dat); // Copia del nodo

                if (headlst.Get() == null) {
                    // È il PRIMO elemento della sottosequenza (idx == f)
                    headlst.Set(node);
                    taillst.Set(node); // Inizializziamo anche la coda!
                } else {
                    // Sono elementi successivi
                    taillst.Get().SetNext(node); // 1. Collega il vecchio al nuovo
                    taillst.Set(node);           // 2. Sposta il puntatore coda sul nuovo
                }
            }

            // C. Incrementa indice e continua
            idx.Set(currentIdx + 1);
            return false;
        });

        // Restituisce la nuova catena usando il costruttore protetto (NewChain)
        // La dimensione è matematicamente (to - from + 1)
        return NewChain(t - f + 1, headlst.Get(), taillst.Get());
    }

    @Override
    public Data GetFirst(){
        if(headref.IsNull()) throw new IndexOutOfBoundsException("head is null/emtpy");
        return headref.Get().Get();
    }

    @Override
    public Data GetLast(){
        if(tailref.IsNull()) throw new IndexOutOfBoundsException("tail is null/emtpy");
        return tailref.Get().Get();
    }


  /* ************************************************************************ */
  /* Override specific member functions from RemovableAtSequence              */
  /* ************************************************************************ */

    @Override
    public void RemoveFirst(){
        if(headref.IsNull()) throw new IndexOutOfBoundsException("Empty");
        LLNode<Data> node = headref.Get();
        if(tailref.Get() == node){
            headref.Set(null);
            tailref.Set(null);
        } else {
            headref.Set(headref.Get().GetNext().Get());
        }
        size.Decrement();
    }

    @Override
    public Data FirstNRemove(){
        LLNode<Data> node = headref.Get();
        if(node == null) return null;
        Data dat = node.Get();
        RemoveFirst();
        return dat;
    }

    @Override
    public void RemoveLast(){
        if(headref.IsNull()) throw new IndexOutOfBoundsException("Empty");
        BackwardIterator<Box<LLNode<Data>>> iter = BRefIterator();
        iter.GetCurrent().Set(null);
        iter.Prev();
        tailref.Set(iter.GetCurrent().Get());
        size.Decrement();
    }

    @Override
    public Data AtNRemove(Natural pos){
        long index = ExcIfOutOfBound(pos);
        if(index == 0){
            return FirstNRemove();
        } else if(index == Size().ToLong() - 1) {
            return LastNRemove();
        } else {
            ForwardIterator<Box<LLNode<Data>>> iter = FRefIterator();
            iter.Next(Natural.Of(index));
            Box<LLNode<Data>> curr = iter.GetCurrent();
            LLNode<Data> node = curr.Get();
            curr.Set(node.GetNext().Get());
            size.Decrement();
            return node.Get();
        }
    }

    @Override
    public Data LastNRemove(){
        LLNode<Data> node = tailref.Get();
        if(node == null) return null;
        Data dat = node.Get();
        RemoveLast();
        return dat;
    }

  /* ************************************************************************ */
  /* Override specific member functions from Collection                       */
  /* ************************************************************************ */

    @Override
    public boolean Filter(Predicate<Data> fun){
        MutableNatural oldsize = size;
        if(fun !=null){
            ForwardIterator<Box<LLNode<Data>>> iter = FRefIterator();
            LLNode<Data> prd = null;
            while(iter.IsValid()){
                Box<LLNode<Data>> curr = iter.GetCurrent();
                LLNode<Data> node = curr.Get();
                if(fun.Apply(node.Get())){
                    iter.Next();
                } else {
                    curr.Set(node.GetNext().Get());
                    if(tailref.Get() == node) {
                        tailref.Set(prd);
                    }
                    size.Decrement();
                }
                prd = node; // prd = curr.Get();
            }
        }
        return !size.equals(oldsize);
    }

}

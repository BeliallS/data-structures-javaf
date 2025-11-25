package apsd.classes.containers.sequences;

import apsd.classes.containers.sequences.abstractbases.DynLinearVectorBase;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.sequences.MutableSequence;

/** Object: Concrete dynamic (linear) vector implementation. */
public class DynVector<Data> extends DynLinearVectorBase<Data> {

    public DynVector(){
        super();
    }

    public DynVector(Natural inisize) {
        super(inisize);
    }

    public DynVector(TraversableContainer<Data> con) {
        // 1. Chiama super(con.Size()). Questo alloca arr con la capacità
        //    corretta, ma imposta this.size = 0L (da DynLinearVectorBase).
        super(con.Size());

        // 2. Copia gli elementi nell'array 'arr' (ereditato)
        final Natural index = new Natural(0L);
        con.TraverseForward(dat -> {
            arr[(int) index.Increment().ToLong()] = dat;
            return false; // Continua
        });

        // 3. (CRUCIALE) Aggiorna this.size (ereditato) al numero
        //    di elementi effettivamente copiati.
        this.size = index.ToLong();
    }

    @SuppressWarnings("unchecked")
    protected DynVector(Data[] arr) {
        super(); // Chiama il costruttore di default
        this.arr = (arr != null) ? arr : (Data[]) new Object[0];
        this.size = this.arr.length;
    }

    @Override
    protected MutableSequence<Data> NewVector(Data[] arr) {
        return new DynVector<>(arr);
    }

    @Override
    public void InsertAt(Data element, Natural position) throws IndexOutOfBoundsException {
        long pos = position.ToLong();
        if (pos > this.size || pos < 0) {
            throw new IndexOutOfBoundsException("Cannot InsertAt position " + pos + "; size is " + this.size);
        }

        // 1. Chiama ShiftRight. Questo metodo (secondo il test)
        //    deve:
        //    a) Chiamare Expand(1) (che aumenta this.size e chiama Grow())
        //    b) Spostare gli elementi
        //    c) Fare il Null-out del buco a 'pos'
        ShiftRight(position, Natural.ONE);

        // 2. Scrivi l'elemento nel "buco"
        //    (Scriviamo direttamente, bypassando SetAt() e il suo
        //    controllo ExcIfOutOfBound(pos < size))
        arr[(int)pos] = element;
    }


    /**
     * (Implementazione O(N))
     * Rimuove un elemento alla posizione specificata e lo restituisce.
     * @param position l'indice dell'elemento da rimuovere (da 0 a size-1)
     * @return l'elemento che è stato rimosso
     * @throws IndexOutOfBoundsException se la posizione è fuori dai limiti
     */
    @Override
    public Data AtNRemove(Natural position) throws IndexOutOfBoundsException {
        // 1. Controlla i limiti e ottieni l'elemento
        Data dat = GetAt(position);

        // 2. Sposta gli elementi a sinistra E chiama Reduce(1)
        //    (ShiftLeft ora gestisce la riduzione della size)
        ShiftLeft(position, Natural.ONE);

        // 3. Rimuovi questa chiamata (ora è duplicata)
        // Reduce(Natural.ONE);

        // 4. Restituisci l'elemento
        return dat;
    }

    /* ************************************************************************ */
    /* Override specific member functions from Vector (Default O(N^2))          */
    /* ************************************************************************ */

    /**
     * (Override O(N))
     * Sposta un blocco di elementi a sinistra, usando System.arraycopy.
     * @param pos la posizione di *destinazione*
     * @param num il numero di posizioni di cui spostare
     */
    @Override
    public void ShiftLeft(Natural pos, Natural num) {
        long startPos = pos.ToLong();
        long shift = num.ToLong();
        if (shift <= 0 || startPos < 0) return;

        // Se startPos è oltre la size, non c'è nulla da ridurre/spostare
        if (startPos >= this.size) return;

        long readPos = startPos + shift;

        // Calcola quanti elementi copiare
        int len = 0;
        if (readPos < this.size) {
            len = (int) (this.size - readPos);
        }
        // Se readPos >= this.size, len rimane 0 (niente da copiare)

        if (len > 0) {
            System.arraycopy(arr, (int) readPos, arr, (int) startPos, len);
        }

        // *** CORREZIONE: Chiama Reduce(num) come richiesto dal test ***
        // Reduce (in DynLinearVectorBase) farà:
        // 1. Null-out degli slot [newSize ... oldSize-1]
        // 2. Decrementa this.size di 'num'
        // 3. Chiama Shrink()
        Reduce(num);
    }
    /**
     * (Override O(N) corretto)
     * Sposta un blocco di elementi a destra, usando System.arraycopy.
     * @param pos la posizione di *partenza*
     * @param num il numero di posizioni di cui spostare
     */
    @Override
    public void ShiftRight(Natural pos, Natural num) throws IndexOutOfBoundsException {
        long startPos = pos.ToLong();
        long shift = num.ToLong();
        if (shift <= 0) return;

        // Assicura che startPos sia valido (non oltre la size)
        if (startPos > this.size) {
            startPos = this.size;
        }

        long oldSize = this.size;

        // 1. *** CORREZIONE: Chiama Expand(num) come richiesto dal test ***
        //    Expand (in DynLinearVectorBase) chiama Grow() E incrementa this.size di 'num'.
        Expand(num);

        long newSize = this.size; // newSize == oldSize + shift

        // 2. Calcola quanti elementi copiare
        int len = (int) (oldSize - startPos);
        if (len > 0) {
            // Sposta gli elementi da [startPos ... oldSize-1]
            // a [startPos+shift ... newSize-1]
            System.arraycopy(arr, (int) startPos, arr, (int) (startPos + shift), len);
        }

        // 3. *** CORREZIONE: Null-out del "buco" creato ***
        // Il buco è da [startPos] a [startPos + shift - 1]
        long endNull = startPos + shift;
        for (long i = startPos; i < endNull && i < newSize; i++) {
            arr[(int)i] = null;
        }
    }

    @Override
    public DynVector<Data> SubVector(Natural from, Natural to) {
        return (DynVector<Data>) SubSequence(from, to);
    }
}

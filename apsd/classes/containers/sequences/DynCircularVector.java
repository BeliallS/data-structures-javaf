package apsd.classes.containers.sequences;

import apsd.classes.containers.sequences.abstractbases.DynCircularVectorBase;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.sequences.DynVector;
import apsd.interfaces.containers.sequences.MutableSequence;

/** Object: Concrete dynamic circular vector implementation. */
public class DynCircularVector<Data> extends DynCircularVectorBase<Data> {

    public DynCircularVector() {
        super(); // Chiama DynCircularVectorBase()
    }


    public DynCircularVector(Natural inisize) {
        super(inisize); // Chiama DynCircularVectorBase(Natural)
    }

    public DynCircularVector(TraversableContainer<Data> con) {
        // 1. Chiama super(con.Size()). Questo alloca arr con la capacità
        //    corretta, ma imposta this.size = 0L e this.start = 0L.
        super(con.Size());

        // 2. Copia gli elementi nell'array 'arr' (ereditato)
        //    L'array è lineare perché start=0 e size=0.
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
    protected DynCircularVector(Data[] arr) {
        super(); // Chiama il costruttore di default
        this.arr = (arr != null) ? arr : (Data[]) new Object[0];
        this.start = 0L; // Un nuovo array è sempre lineare
        this.size = this.arr.length; // Il nuovo array è pieno
    }

    @Override
    protected MutableSequence<Data> NewVector(Data[] arr) {
        return new DynCircularVector<>(arr);
    }

    @Override
    public void InsertAt(Data element, Natural position) throws IndexOutOfBoundsException {
        long pos = position.ToLong();
        if (pos > this.size || pos < 0) {
            throw new IndexOutOfBoundsException("Cannot InsertAt position " + pos + "; size is " + this.size);
        }

        // 1. Ensure capacity
        Grow(Natural.ONE); // This might change arr, arr.length, and start

        // 2. Decide which way to shift elements (optimizing for circular buffer)
        // If inserting in the first half, shift left. Otherwise, shift right.
        if (pos < this.size / 2) {
            // Shift elements [0..pos-1] to the left
            this.start = (this.start - 1 + arr.length) % arr.length;
            for (long i = 0; i < pos; i++) {
                long oldPhysical = (this.start + 1 + i) % arr.length;
                long newPhysical = (this.start + i) % arr.length;
                arr[(int)newPhysical] = arr[(int)oldPhysical];
            }
        } else {
            // Shift elements [pos..size-1] to the right
            for (long i = this.size - 1; i >= pos; i--) {
                long oldPhysical = (this.start + i) % arr.length;
                long newPhysical = (this.start + i + 1) % arr.length;
                arr[(int)newPhysical] = arr[(int)oldPhysical];
            }
        }

        // 3. Insert the new element at the now-empty logical position `pos`
        long physicalIndex = (this.start + pos) % arr.length;
        arr[(int)physicalIndex] = element;

        // 4. Increment size
        this.size++;
    }

    /**
     * (Implementazione O(1)/O(N))
     * Rimuove un elemento. Ottimizzato O(1) per testa e coda.
     * @param position l'indice dell'elemento da rimuovere (da 0 a size-1)
     * @return l'elemento che è stato rimosso
     * @throws IndexOutOfBoundsException se la posizione è fuori dai limiti
     */
    @Override
    public Data AtNRemove(Natural position) throws IndexOutOfBoundsException {
        // 1. Controlla i limiti e ottieni l'elemento
        //    GetAt(pos) è ereditato e chiama ExcIfOutOfBound(pos)
        //    che controlla pos < this.size (corretto).
        Data dat = GetAt(position);
        long pos = position.ToLong();

        // 2. Logica di Rimozione (Ottimizzata per Deq)

        if (pos == 0) { // Rimozione dalla Testa (O(1))
            // Fa il null-out del vecchio 'start' (per GC)
            SetAt(null, Natural.ZERO);
            // Sposta 'start' in avanti
            this.start = (this.start + 1) % arr.length;
        } else if (pos == this.size - 1) { // Rimozione dalla Coda (O(1))
            // Fa il null-out dell'ultimo elemento logico
            SetAt(null, position);
        } else { // Rimozione dal Mezzo (O(N))
            // Sposta a sinistra gli elementi da 'pos+1' a 'size-1'
            for (long i = pos; i < this.size - 1; i++) {
                // GetAt(i+1) -> SetAt(i)
                SetAt(GetAt(Natural.Of(i+1)), Natural.Of(i));
            }
            // Fa il null-out dell'ultimo elemento (ora duplicato)
            SetAt(null, Natural.Of(this.size - 1));
        }

        // 3. Decrementa la dimensione e controlla Shrink
        //    Reduce(ONE) (ereditato) fa:
        //    - (Non fa il null-out, l'abbiamo fatto noi)
        //    - decrementa this.size
        //    - chiama Shrink() (ereditato)
        // In questo caso, è più semplice fare:
        this.size--;
        Shrink(); // Chiama Shrink manualmente

        // 4. Restituisci l'elemento
        return dat;
    }

    @Override
    public DynVector<Data> SubVector(Natural from, Natural to) {
        return (DynCircularVector<Data>) SubSequence(from, to);
    }


}

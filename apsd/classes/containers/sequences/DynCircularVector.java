package apsd.classes.containers.sequences;

import apsd.classes.containers.sequences.abstractbases.DynCircularVectorBase;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.sequences.DynVector;
import apsd.interfaces.containers.sequences.MutableSequence;

/**
 * Implementazione concreta di un vettore circolare dinamico.
 *
 * @param <Data> Il tipo di dati memorizzati nel vettore.
 */
public class DynCircularVector<Data> extends DynCircularVectorBase<Data> {

    /**
     * Costruttore di default. Inizializza un vettore vuoto.
     */
    public DynCircularVector() {
        super();
    }

    /**
     * Costruttore con dimensione iniziale.
     *
     * @param inisize La capacità iniziale del vettore.
     */
    public DynCircularVector(Natural inisize) {
        super(inisize);
    }

    /**
     * Costruttore che inizializza il vettore con gli elementi di un contenitore traversabile.
     *
     * @param con Il contenitore da cui copiare gli elementi.
     */
    public DynCircularVector(TraversableContainer<Data> con) {
        super(con.Size());
        final Natural index = new Natural(0L);
        con.TraverseForward(dat -> {
            arr[(int) index.Increment().ToLong()] = dat;
            return false; // Continua la traversata
        });
        this.size = index.ToLong();
    }

    /**
     * Costruttore protetto che crea un nuovo vettore da un array esistente.
     * Usato internamente per le operazioni di sub-sequenza.
     *
     * @param arr L'array di dati da cui creare il vettore.
     */
    @SuppressWarnings("unchecked")
    protected DynCircularVector(Data[] arr) {
        super();
        this.arr = (arr != null) ? arr : (Data[]) new Object[0];
        this.start = 0L;
        this.size = this.arr.length;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected MutableSequence<Data> NewVector(Data[] arr) {
        return new DynCircularVector<>(arr);
    }

    /**
     * Inserisce un elemento in una posizione specifica del vettore.
     * <p>
     * Questa implementazione è ottimizzata per un buffer circolare. Se l'inserimento
     * avviene nella prima metà del vettore, gli elementi a sinistra vengono spostati
     * a sinistra. Altrimenti, gli elementi a destra vengono spostati a destra.
     * Questo minimizza il numero di elementi da spostare.
     *
     * @param element  L'elemento da inserire.
     * @param position La posizione logica in cui inserire l'elemento (da 0 a size).
     * @throws IndexOutOfBoundsException se la posizione è fuori dai limiti.
     */
    @Override
    public void InsertAt(Data element, Natural position) throws IndexOutOfBoundsException {
        long pos = position.ToLong();
        if (pos > this.size || pos < 0) {
            throw new IndexOutOfBoundsException("Cannot InsertAt position " + pos + "; size is " + this.size);
        }

        Grow(Natural.ONE);

        if (pos < this.size / 2) {
            this.start = (this.start - 1 + arr.length) % arr.length;
            for (long i = 0; i < pos; i++) {
                long oldPhysical = (this.start + 1 + i) % arr.length;
                long newPhysical = (this.start + i) % arr.length;
                arr[(int)newPhysical] = arr[(int)oldPhysical];
            }
        } else {
            for (long i = this.size - 1; i >= pos; i--) {
                long oldPhysical = (this.start + i) % arr.length;
                long newPhysical = (this.start + i + 1) % arr.length;
                arr[(int)newPhysical] = arr[(int)oldPhysical];
            }
        }

        long physicalIndex = (this.start + pos) % arr.length;
        arr[(int)physicalIndex] = element;

        this.size++;
    }

    /**
     * Rimuove un elemento da una posizione specifica del vettore.
     * <p>
     * L'implementazione è ottimizzata per operazioni O(1) in testa e in coda.
     * Per la testa, l'indice `start` viene semplicemente avanzato. Per la coda,
     * la dimensione viene decrementata. Per le posizioni intermedie, gli elementi
     * vengono spostati a sinistra (O(N)).
     *
     * @param position l'indice dell'elemento da rimuovere (da 0 a size-1).
     * @return l'elemento che è stato rimosso.
     * @throws IndexOutOfBoundsException se la posizione è fuori dai limiti.
     */
    @Override
    public Data AtNRemove(Natural position) throws IndexOutOfBoundsException {
        Data dat = GetAt(position);
        long pos = position.ToLong();

        if (pos == 0) {
            SetAt(null, Natural.ZERO);
            this.start = (this.start + 1) % arr.length;
        } else if (pos == this.size - 1) {
            SetAt(null, position);
        } else {
            for (long i = pos; i < this.size - 1; i++) {
                SetAt(GetAt(Natural.Of(i+1)), Natural.Of(i));
            }
            SetAt(null, Natural.Of(this.size - 1));
        }

        this.size--;
        Shrink();

        return dat;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public DynVector<Data> SubVector(Natural from, Natural to) {
        return (DynCircularVector<Data>) SubSequence(from, to);
    }
}

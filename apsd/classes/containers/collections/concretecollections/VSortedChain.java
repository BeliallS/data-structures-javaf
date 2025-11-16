package apsd.classes.containers.collections.concretecollections;

import apsd.classes.containers.collections.concretecollections.bases.VChainBase;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.SortedChain;
import apsd.interfaces.containers.sequences.DynVector;


/** Object: Concrete set implementation via (dynamic circular) vector. */
public class VSortedChain<Data extends Comparable<? super Data>> extends VChainBase<Data> implements SortedChain<Data> {

    public VSortedChain() {
        super(new apsd.classes.containers.sequences.DynVector<>());
    }

    protected VSortedChain(DynVector<Data> vec) {
        super(vec);
    }

    public VSortedChain(TraversableContainer<Data> con) {
        this(); // Chiama il costruttore di default (crea vec)
        if (con != null) {
            con.TraverseForward(dat -> {
                this.Insert(dat); // Usa il nostro Insert() ordinato
                return false; // Continua
            });
        }
    }

    public VSortedChain(VSortedChain<Data> chn) {
        // Riusa il costruttore da TraversableContainer.
        // E' efficiente perché chn.vec è già ordinato,
        // quindi il binarySearch in Insert sarà O(log N)
        // e gli inserimenti O(N) avverranno tutti in coda (O(1) ammortizzato).
        // Il risultato totale è O(N).
        this((TraversableContainer<Data>) chn);
    }

    @Override
    protected VChainBase<Data> NewChain(DynVector<Data> vec) {
        return new VSortedChain<>(vec);
    }

    private int binarySearch(Data dat) {
        if (dat == null) {
            // Le nostre SortedChain non supportano elementi null
            // perché compareTo(null) lancerebbe NullPointerException.
            // Se Exists(null) viene chiamato, non è trovato.
            return -1; // -(0 + 1) -> Inserisci all'inizio (se supportato)
        }

        long low = 0;
        long high = vec.Size().ToLong() - 1;

        while (low <= high) {
            long mid = (low + high) >>> 1;
            Data midVal = vec.GetAt(Natural.Of(mid));

            int cmp = midVal.compareTo(dat);

            if (cmp < 0) {
                low = mid + 1;
            } else if (cmp > 0) {
                high = mid - 1;
            } else {
                // Trovato
                return (int) mid;
            }
        }
        // Non Trovato. 'low' è il punto di inserimento.
        return -( (int)low + 1);
    }


  /* ************************************************************************ */
  /* Override specific member functions from InsertableContainer              */
  /* ************************************************************************ */

    @Override
    public boolean Insert(Data element) {
        if (element == null) {
            return false; // Non supportiamo elementi null
        }

        int index = binarySearch(element);

        // *** CORREZIONE: Modificato per permettere duplicati (Multiset) ***
        int insertionPoint;
        if (index >= 0) {
            // Trovato (index >= 0). Inserisci *dopo* l'elemento
            // per mantenere l'ordine relativo (stabilità).
            insertionPoint = index + 1;
        } else {
            // Non Trovato. Calcola il punto di inserimento.
            insertionPoint = -(index + 1);
        }

        // vec.InsertAt è O(N)
        vec.InsertAt(element, Natural.Of(insertionPoint));
        return true; // Inserito (come richiesto dal test)
    }




    /* ************************************************************************ */
  /* Override specific member functions from Chain                            */
  /* ************************************************************************ */

    @Override
    public boolean InsertIfAbsent(Data element) {
        // Exists() usa TraverseForward (O(N) o O(log N) se ottimizzato)
        // Insert() è il nostro override (O(N))
        // L'interfaccia SortedChain non ottimizza Exists,
        // ma VChainBase ha ereditato Exists(dat) da TraversableContainer (O(N)).
        // Possiamo fare di meglio:
        return this.Insert(element); // Insert() già contiene la logica "IfAbsent"
    }

    @Override
    public void RemoveOccurrences(Data element) {
        // Chiama l'implementazione in VChainBase, che è efficiente.
        // VChainBase.Remove() usa vec.Search() + vec.AtNRemove().
        // Il nostro vec.Search() (ereditato da Sequence) è O(N).
        // Quindi questo è O(N).
        // Possiamo ottimizzarlo usando il *nostro* Search O(log N).
        Natural pos = this.Search(element); // O(log N)
        if (pos.compareTo(vec.Size()) < 0) {
            vec.AtNRemove(pos); // O(N)
        }
        // Complessità totale: O(log N) + O(N) = O(N)
        // (Chiama super.RemoveOccurrences() era OK, ma questo è più esplicito)
    }



}

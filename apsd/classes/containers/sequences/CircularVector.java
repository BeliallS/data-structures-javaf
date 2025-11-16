package apsd.classes.containers.sequences;

import apsd.classes.containers.sequences.abstractbases.CircularVectorBase;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.sequences.MutableSequence;

/** Object: Concrete (static) circular vector implementation. */
public class CircularVector<Data> extends CircularVectorBase<Data>{

    public CircularVector() {
        super(); // Chiama CircularVectorBase()
    }

    public CircularVector(Natural inisize) {
        super(inisize); // Chiama CircularVectorBase(inisize)
    }

    public CircularVector(TraversableContainer<Data> con) {
        // 1. Alloca arr con la dimensione del container e start=0
        super(con.Size());

        // 2. Copia gli elementi in modo lineare (arr[0], arr[1], ...)
        //    'arr' e 'start' sono ereditati. 'start' è 0.
        final Natural index = new Natural(0L);
        con.TraverseForward(dat -> {
            arr[(int) index.Increment().ToLong()] = dat;
            return false; // Continua
        });
    }

    @SuppressWarnings("unchecked")
    protected CircularVector(Data[] arr) {
        super(); // Chiama il costruttore di default di CircularVectorBase
        this.arr = (arr != null) ? arr : (Data[]) new Object[0];
        this.start = 0L; // Un nuovo array (da SubSequence) è sempre lineare
    }

    @Override
    protected MutableSequence<Data> NewVector(Data[] arr) {
        return new CircularVector<>(arr);
    }



}

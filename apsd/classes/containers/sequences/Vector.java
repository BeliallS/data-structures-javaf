package apsd.classes.containers.sequences;

import apsd.classes.containers.sequences.abstractbases.LinearVectorBase;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.sequences.MutableSequence;

/** Object: Concrete (static linear) vector implementation. */
public class Vector<Data> extends LinearVectorBase<Data> {

    public Vector() {
        super();
    }

    public Vector(Natural inisize) {
        super(inisize);
    }

    public Vector(TraversableContainer<Data> con) {
        // 1. Alloca arr con la dimensione del container
        super(con.Size());

        // 2. Copia gli elementi
        final Natural index = new Natural(0L);
        con.TraverseForward(dat -> {
            arr[(int) index.Increment().ToLong()] = dat;
            return false; // Continua
        });
    }

    @SuppressWarnings("unchecked")
    protected Vector(Data[] arr) {
        super();
        this.arr = (arr != null) ? arr : (Data[]) new Object[0];
    }

    @Override
    protected MutableSequence<Data> NewVector(Data[] arr) {
        return new Vector<>(arr);
    }

}

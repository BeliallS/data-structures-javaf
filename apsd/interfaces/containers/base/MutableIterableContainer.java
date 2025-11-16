package apsd.interfaces.containers.base;

import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;

/** Interface: IterableContainer con supporto all'iterazione mutabile. */
public interface MutableIterableContainer<Data> extends IterableContainer<Data>{

    /**
     * @return un iteratore mutabile in avanti.
     * (Override covariante di FIterator() da IterableContainer)
     */
    @Override
    MutableForwardIterator<Data> FIterator(); // ****

    /**
     * @return un iteratore mutabile all'indietro.
     */
    @Override
    MutableBackwardIterator<Data> BIterator(); // ****


  // ...

}

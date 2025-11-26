package apsd.interfaces.containers.iterators;

/** Interface: Iteratore mutabile. */
public interface MutableIterator<Data> extends Iterator<Data>{

    void SetCurrent(Data dat) throws java.util.NoSuchElementException;

}

package apsd.interfaces.containers.deqs;

import apsd.interfaces.containers.base.ClearableContainer;
import apsd.interfaces.containers.base.InsertableContainer;


public interface Queue<Data> extends ClearableContainer, InsertableContainer<Data> {

    /**
     * @return l'elemento in testa alla coda.
     */
    Data Head();

    /**
     * Rimuove l'elemento in testa alla coda.
     */
    Data Dequeue();

    /**
     * @return l'elemento che era in testa e lo rimuove.
     */
    default Data HeadNDequeue(){
        Data dat = Head();
        Dequeue();
        return dat;
    }

    /**
     * Aggiunge un elemento in fondo alla coda.
     * @param dat l'elemento da aggiungere.
     */
    void Enqueue(Data dat);

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

    /**
     * Implementa Clear() usando i nuovi metodi
     * Svuota la coda chiamando Dequeue() finché non è vuota.
     */
    @Override
    default void Clear() {
        while (!IsEmpty()) {
            Dequeue();
        }
    }

  /* ************************************************************************ */
  /* Override specific member functions from InsertableContainer              */
  /* ************************************************************************ */

    /**
     * Implementa Insert() mappandolo semanticamente a Enqueue().
     * Come da test, si assume che Enqueue() abbia successo e quindi Insert() ritorni true.
     */
    @Override
    default boolean Insert(Data dat) {
        Enqueue(dat);
        return true;
    }

}

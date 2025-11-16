package apsd.interfaces.containers.deqs;

import apsd.interfaces.containers.base.ClearableContainer;
import apsd.interfaces.containers.base.InsertableContainer;

public interface Stack<Data> extends ClearableContainer, InsertableContainer<Data> { // Must extend ClearableContainer and InsertableContainer

    /**
     * @return l'elemento nella cima dello stack.
     */
  Data Top();

    /**
     * Rimuove l'elemento nella cima dello stack
     */
  void Pop();

    /**
     * Estrae e rimuove l'elemento nella cima dello stack
     * @return l'elemento che era nella cima stack
     */
  default Data TopNPop(){
      Data dat = Top();
      Pop();
      return dat;
  }

    /**
     * Sostituisce l'elemento nella cima dello stack (Pop + Push)
     * @param dat nuovo elemento da mettere nella cima
     */
  default void SwapTop(Data dat){
      Pop();
      Push(dat);
  }

    /**
     * Scambia l'elemento in cima dello stack con uno nuovo.
     * @param dat il nuovo elemento da mettere in cima.
     * @return l'elemento che era precedentemente in cima.
     */
  default Data TopNSwap(Data dat){
      Data oldtop = Top();
      Pop();
      Push(dat);
      return oldtop;
  }

    /**
     * Inserisce un'elemento nella cima dello stack
     * @param dat l'elemento da inserire
     */
  void Push(Data dat);

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

    /**
     * Implementa Clear() usando il nuovo metodo
     * Svuota lo stack chiamando Pop() finché non è vuoto.
     */
    @Override
    default void Clear(){
        while(!IsEmpty()){
            Pop();
        }
    }
  /* ************************************************************************ */
  /* Override specific member functions from InsertableContainer              */
  /* ************************************************************************ */

    /**
     * Implementa Insert() mappandolo semanticamente a Push()
     */
    @Override
    default boolean Insert(Data dat) {
        Push(dat);
        return true;
    }

}

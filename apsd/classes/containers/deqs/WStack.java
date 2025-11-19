package apsd.classes.containers.deqs;

import apsd.classes.containers.collections.concretecollections.LLList;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.List;
import apsd.interfaces.containers.deqs.Stack;

/** Object: Wrapper stack implementation. */
public class WStack<Data> implements Stack<Data>{

    protected final List<Data> lst;

    public WStack() {
        this.lst = new LLList<>();
    }

    public WStack(List<Data> lst) {
        if (lst == null) {
            throw new NullPointerException("List cannot be null");
        }
        this.lst = lst;
    }

    public WStack(TraversableContainer<Data> con) {
        this();
        if (con != null) {
            con.TraverseForward(dat -> {
                this.Push(dat);
                return false;
            });
        }
    }

    public WStack(List<Data> lst, TraversableContainer<Data> con) {
        if (lst == null) {
            throw new NullPointerException("List cannot be null");
        }
        this.lst = lst;
        if (con != null) {
            con.TraverseForward(dat -> {
                this.Push(dat);
                return false;
            });
        }
    }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

    @Override
    public Natural Size() {
        return lst.Size();
    }

    /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

    @Override
    public void Clear() {
        lst.Clear();
    }

  /* ************************************************************************ */
  /* Override specific member functions from Stack                            */
  /* ************************************************************************ */

    @Override
    public Data Top() {
        if (IsEmpty()) {
            return null;
        }
        return lst.GetFirst();
    }

    @Override
    public void Pop() {
        if (!IsEmpty()) {
            lst.RemoveFirst();
        }
    }

    @Override
    public void Push(Data dat) {
        lst.InsertFirst(dat);
    }

    @Override
    public Data TopNPop() {
        if (IsEmpty()) {
            return null;
        }
        return lst.FirstNRemove();
    }

    @Override
    public void SwapTop(Data dat) {
        Pop();
        Push(dat);
    }

    @Override
    public Data TopNSwap(Data dat) {
        if (IsEmpty()) {
            return null;
        }
        return lst.GetNSetFirst(dat);
    }

}

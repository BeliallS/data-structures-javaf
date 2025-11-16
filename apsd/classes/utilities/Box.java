package apsd.classes.utilities;

import apsd.interfaces.traits.MutableReference;
import java.util.Objects;

/**
 * Un contenitore mutabile per un singolo valore di tipo {@code Data}.
 * Utile per simulare il comportamento di un puntatore o di un riferimento,
 * consentendo di passare oggetti per riferimento e di modificarne il contenuto.
 */
public class Box<Data> implements MutableReference<Data> {

  /** Il valore interno memorizzato in questo Box. */
  protected Data dat = null;

  /**
   * Costruisce un Box vuoto (contenente {@code null}).
   */
  public Box() {}

  /**
   * Costruisce un Box contenente il valore specificato.
   * @param dat Il valore da memorizzare.
   */
  public Box(Data dat) {
    this.dat = dat;
  }

  /**
   * Costruttore di copia.
   * @param box Il Box da cui copiare il valore; non deve essere {@code null}.
   * @throws NullPointerException se {@code box} è {@code null}.
   */
  public Box(Box<Data> box) throws NullPointerException {
    if (box == null) { throw new NullPointerException("Il Box di origine non può essere null!"); }
    this.dat = box.dat;
  }

  /**
   * Assegna il valore di un altro Box a questo.
   * @param box Il Box da cui copiare il valore; non deve essere {@code null}.
   * @throws NullPointerException se {@code box} è {@code null}.
   */
  public void Assign(Box<Data> box) throws NullPointerException {
    if (box == null) { throw new NullPointerException("Il Box di origine non può essere null!"); }
    this.dat = box.dat;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Data Get() {
    return dat;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void Set(Data dat) {
    this.dat = dat;
  }

  @Override
  public int hashCode() {
    return Objects.hash(dat);
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (!(obj instanceof Box<?>)) return false;
    return Objects.equals(dat, ((Box<?>) obj).dat);
  }

  @Override
  public String toString() {
    return "Box(" + dat + ")";
  }

}

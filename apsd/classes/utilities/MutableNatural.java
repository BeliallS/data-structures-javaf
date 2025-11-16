package apsd.classes.utilities;

import java.util.Objects;

/**
 * Rappresenta un numero naturale (non negativo) in una forma mutabile.
 * Questa classe permette di modificare il valore dell'oggetto dopo la sua creazione.
 */
public final class MutableNatural {

    /** Il valore interno (long) del numero naturale. */
    protected long num = 0L;

    /**
     * Costruisce un {@code MutableNatural} con valore zero.
     */
    public MutableNatural() {}

    /**
     * Costruisce un {@code MutableNatural} da un valore long.
     * @param num Il valore del numero naturale; deve essere non negativo.
     * @throws IllegalArgumentException se il valore è negativo.
     */
    public MutableNatural(long num) throws IllegalArgumentException {
        if (num < 0) { throw new IllegalArgumentException("Il valore di un MutableNatural non può essere negativo: " + num); }
        this.num = num;
    }

    /**
     * Costruisce un {@code MutableNatural} da un oggetto {@link Natural} immutabile.
     * @param nat L'oggetto {@code Natural} da cui copiare il valore; non deve essere {@code null}.
     * @throws NullPointerException se {@code nat} è {@code null}.
     */
    public MutableNatural(Natural nat) throws NullPointerException {
        if (nat == null) { throw new NullPointerException("L'oggetto Natural non può essere null."); }
        num = nat.ToLong();
    }

    /**
     * Costruttore di copia.
     * @param mutnat L'oggetto {@code MutableNatural} da cui copiare il valore; non deve essere {@code null}.
     * @throws NullPointerException se {@code mutnat} è {@code null}.
     */
    public MutableNatural(MutableNatural mutnat) throws NullPointerException {
        if (mutnat == null) { throw new NullPointerException("L'oggetto MutableNatural non può essere null."); }
        num = mutnat.num;
    }

    /**
     * Assegna un nuovo valore (long) a questo oggetto.
     * @param num Il nuovo valore; deve essere non negativo.
     * @return Questo stesso oggetto {@code MutableNatural} (per concatenazione di chiamate).
     * @throws IllegalArgumentException se il valore è negativo.
     */
    public MutableNatural Assign(long num) {
        if (num < 0) { throw new IllegalArgumentException("Il valore di un MutableNatural non può essere negativo: " + num); }
        this.num = num;
        return this;
    }

    /**
     * Assegna il valore di un oggetto {@link Natural} a questo.
     * @param nat L'oggetto da cui copiare il valore; non deve essere {@code null}.
     * @return Questo stesso oggetto {@code MutableNatural}.
     * @throws NullPointerException se {@code nat} è {@code null}.
     */
    public MutableNatural Assign(Natural nat) {
        if (nat == null) { throw new NullPointerException("L'oggetto Natural non può essere null."); }
        num = nat.ToLong();
        return this;
    }

    /**
     * Assegna il valore di un altro {@code MutableNatural} a questo.
     * @param mutnat L'oggetto da cui copiare il valore; non deve essere {@code null}.
     * @return Questo stesso oggetto {@code MutableNatural}.
     * @throws NullPointerException se {@code mutnat} è {@code null}.
     */
    public MutableNatural Assign(MutableNatural mutnat) {
        if (mutnat == null) { throw new NullPointerException("L'oggetto MutableNatural non può essere null."); }
        num = mutnat.num;
        return this;
    }

    /**
     * Imposta il valore di questo numero a zero.
     */
    public void Zero() {
        num = 0L;
    }

    /**
     * Verifica se il valore di questo numero è zero.
     * @return {@code true} se il numero è zero, altrimenti {@code false}.
     */
    public boolean IsZero() {
        return (num == 0);
    }

    /**
     * Verifica se il valore di questo numero è diverso da zero.
     * @return {@code true} se il numero non è zero, altrimenti {@code false}.
     */
    public boolean IsNotZero() {
        return (num != 0);
    }

    /**
     * Imposta il valore di questo numero a uno.
     */
    public void One() {
        num = 1L;
    }

    /**
     * Verifica se il valore di questo numero è uno.
     * @return {@code true} se il numero è uno, altrimenti {@code false}.
     */
    public boolean IsOne() {
        return (num == 1);
    }

    /**
     * Verifica se il valore di questo numero è diverso da uno.
     * @return {@code true} se il numero non è uno, altrimenti {@code false}.
     */
    public boolean IsNotOne() {
        return (num != 1);
    }

    /**
     * Incrementa il valore di questo numero di 1.
     * @throws ArithmeticException se l'incremento causa un overflow.
     */
    public void Increment() throws ArithmeticException {
        if (num == Long.MAX_VALUE) { throw new ArithmeticException("Overflow: impossibile incrementare Long.MAX_VALUE!"); }
        num++;
    }

    /**
     * Restituisce il valore corrente come un nuovo {@link Natural} e poi incrementa questo numero.
     * @return Un nuovo {@link Natural} con il valore prima dell'incremento.
     * @throws ArithmeticException se l'incremento causa un overflow.
     */
    public Natural GetNIncrement() throws ArithmeticException {
        if (num == Long.MAX_VALUE) { throw new ArithmeticException("Overflow: impossibile incrementare Long.MAX_VALUE!"); }
        return Natural.Of(num++);
    }

    /**
     * Restituisce il valore corrente come {@code long} e poi incrementa questo numero.
     * @return Il valore {@code long} prima dell'incremento.
     * @throws ArithmeticException se l'incremento causa un overflow.
     */
    public long GetLongNIncrement() throws ArithmeticException {
        if (num == Long.MAX_VALUE) { throw new ArithmeticException("Overflow: impossibile incrementare Long.MAX_VALUE!"); }
        return num++;
    }

    /**
     * Decrementa il valore di questo numero di 1.
     * @throws ArithmeticException se il decremento causa un underflow (da zero).
     */
    public void Decrement() throws ArithmeticException {
        if (num == 0) { throw new ArithmeticException("Underflow: impossibile decrementare zero!"); }
        num--;
    }

    /**
     * Restituisce il valore corrente come un nuovo {@link Natural} e poi decrementa questo numero.
     * @return Un nuovo {@link Natural} con il valore prima del decremento.
     * @throws ArithmeticException se il decremento causa un underflow.
     */
    public Natural GetNDecrement() throws ArithmeticException {
        if (num == 0) { throw new ArithmeticException("Underflow: impossibile decrementare zero!"); }
        return Natural.Of(num--);
    }

    /**
     * Restituisce il valore corrente come {@code long} e poi decrementa questo numero.
     * @return Il valore {@code long} prima del decremento.
     * @throws ArithmeticException se il decremento causa un underflow.
     */
    public long GetLongNDecrement() throws ArithmeticException {
        if (num == 0) { throw new ArithmeticException("Underflow: impossibile decrementare zero!"); }
        return num--;
    }

    /**
     * Restituisce il valore di questo numero come {@code long}.
     * @return Il valore {@code long}.
     */
    public long ToLong() {
        return num;
    }

    /**
     * Converte questo {@code MutableNatural} in un {@link Natural} immutabile.
     * @return Un nuovo oggetto {@link Natural} con lo stesso valore.
     */
    public Natural ToNatural() {
        return Natural.Of(num);
    }

    @Override
    public int hashCode() {
        return Objects.hash(num);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MutableNatural)) return false;
        return (num == ((MutableNatural) obj).num);
    }

    @Override
    public String toString() {
        return Long.toString(num);
    }

    /** Costanti pre-calcolate per zero e uno. */
    public static final MutableNatural ZERO = new MutableNatural(0L);
    public static final MutableNatural ONE = new MutableNatural(1L);

    /**
     * Metodo factory per creare un {@code MutableNatural} da un valore long.
     * @param num il valore da incapsulare.
     * @return l'oggetto {@code MutableNatural} corrispondente.
     * @throws IllegalArgumentException se num < 0.
     */
    public static MutableNatural Of(long num) {
        if (num == 0) return ZERO;
        if (num == 1) return ONE;
        return new MutableNatural(num);
    }

    /**
     * Metodo factory per creare un {@code MutableNatural} da un altro {@code MutableNatural}.
     * @param mutnat il valore da cui creare.
     * @return l'oggetto {@code MutableNatural} corrispondente.
     */
    public static MutableNatural Of(MutableNatural mutnat) {
        if (mutnat == null) throw new NullPointerException("L'oggetto MutableNatural non può essere null.");
        if (mutnat.IsZero()) return ZERO;
        if (mutnat.IsOne()) return ONE;
        return new MutableNatural(mutnat);
    }

    /**
     * Metodo factory per creare un {@code MutableNatural} da un {@code Natural}.
     * @param nat il valore da cui creare.
     * @return l'oggetto {@code MutableNatural} corrispondente.
     */
    public static MutableNatural Of(Natural nat) {
        if (nat == null) throw new NullPointerException("L'oggetto Natural non può essere null.");
        if (nat.IsZero()) return ZERO;
        if (nat.IsOne()) return ONE;
        return new MutableNatural(nat);
    }
}

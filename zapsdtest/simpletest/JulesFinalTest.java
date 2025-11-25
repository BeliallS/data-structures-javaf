package zapsdtest.simpletest;

import apsd.classes.containers.sequences.DynCircularVector;
import apsd.classes.utilities.Natural;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Jules Final Safety Checks")
public class JulesFinalTest {

    @Test
    @DisplayName("Check: ShiftRight su Vettore Circolare VUOTO")
    public void testCircularEmptyShift() {
        // Questo test verifica il comportamento di ShiftRight su un vettore vuoto.
        DynCircularVector<Integer> vec = new DynCircularVector<>();

        // Azione: ShiftRight(0, 1) su un vettore vuoto.
        // Poiché ShiftRight è il motore di InsertAt, DEVE espandere il vettore
        // per fare spazio, anche se è vuoto.
        assertDoesNotThrow(() -> vec.ShiftRight(Natural.ZERO, Natural.ONE));

        // Verifica: La dimensione deve essere 1 (abbiamo creato uno spazio vuoto)
        assertEquals(1, vec.Size().ToLong(),
                "ShiftRight su vuoto deve espandere a 1 (per permettere InsertAt del primo elemento)");

        // Verifica: L'elemento creato deve essere null
        assertNull(vec.GetAt(Natural.ZERO), "Il nuovo spazio creato deve essere null");
    }

    @Test
    @DisplayName("Check: Espansione della Capacità (Grow)")
    public void testCapacityExpansion() {
        // Creiamo un vettore piccolissimo (cap=1)
        DynCircularVector<Integer> vec = new DynCircularVector<>(Natural.ONE);

        // Inseriamo 100 elementi per forzare molte riallocazioni (Grow/Realloc)
        for (int i = 0; i < 100; i++) {
            vec.InsertLast(i);
        }

        assertEquals(100, vec.Size().ToLong());
        assertEquals(0, vec.GetFirst());
        assertEquals(99, vec.GetLast());
        // Se questo passa, la tua logica di Realloc circolare è perfetta.
    }
}
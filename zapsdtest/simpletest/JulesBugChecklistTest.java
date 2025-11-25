package zapsdtest.simpletest;

import apsd.classes.containers.collections.concretecollections.LLSortedChain;
import apsd.classes.containers.collections.concretecollections.VSortedChain;
import apsd.classes.containers.sequences.DynVector;
import apsd.classes.utilities.MutableNatural;
import apsd.classes.utilities.Natural;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Jules Bug Checklist: Verifica Finale di Robustezza")
public class JulesBugChecklistTest {

    /* ************************************************************************ */
    /* 1. Test Immutabilità di Natural (Bug Frequente in Insert/Remove)         */
    /* ************************************************************************ */
    @Test
    @DisplayName("Check 1: Immutabilità di Natural vs MutableNatural")
    public void testNaturalImmutabilityLogic() {
        // Scenario: Un programmatore scrive 'Size().Increment()' pensando di cambiare la size.
        Natural nat = new Natural(5L);
        nat.Increment(); // Questa operazione NON DEVE cambiare 'nat'

        assertEquals(5, nat.ToLong(),
                "ERRORE: Natural è stato modificato! Deve essere immutabile.");

        // Scenario Corretto: Usare MutableNatural
        MutableNatural mutNat = new MutableNatural(5L);
        mutNat.Increment();

        assertEquals(6, mutNat.ToLong(),
                "ERRORE: MutableNatural non è stato modificato! Deve essere mutabile.");
    }

    /* ************************************************************************ */
    /* 2. Test Multiset vs Set (Bug di Logica Insert)                           */
    /* ************************************************************************ */
    @Test
    @DisplayName("Check 2: VSortedChain deve comportarsi come Multiset (accettare duplicati)")
    public void testVSortedChainIsMultiset() {
        VSortedChain<Integer> vChain = new VSortedChain<>();

        assertTrue(vChain.Insert(10), "Primo inserimento deve ritornare true");
        assertTrue(vChain.Insert(10),
                "ERRORE: Insert di un duplicato ha ritornato false. Deve essere true (Multiset)!");

        assertEquals(2, vChain.Size().ToLong(),
                "ERRORE: La dimensione non è aumentata dopo l'inserimento del duplicato.");
    }

    @Test
    @DisplayName("Check 2b: LLSortedChain deve comportarsi come Multiset")
    public void testLLSortedChainIsMultiset() {
        LLSortedChain<Integer> llChain = new LLSortedChain<>();

        assertTrue(llChain.Insert(10), "Primo inserimento deve ritornare true");
        assertTrue(llChain.Insert(10),
                "ERRORE: Insert di un duplicato ha ritornato false. Deve essere true (Multiset)!");

        assertEquals(2, llChain.Size().ToLong(),
                "ERRORE: La dimensione non è aumentata dopo l'inserimento del duplicato.");
    }

    /* ************************************************************************ */
    /* 3. Test Vettori Dinamici (Expand/Reduce automatico)                      */
    /* ************************************************************************ */
    @Test
    @DisplayName("Check 3: DynVector ShiftRight deve chiamare Expand (aumentare Size)")
    public void testDynVectorAutoExpand() {
        DynVector<String> vec = new DynVector<>();
        vec.InsertAt("A", Natural.ZERO); // Size = 1
        long initialSize = vec.Size().ToLong();

        // ShiftRight(0, 1) dovrebbe creare un buco e AUMENTARE la size
        vec.ShiftRight(Natural.ZERO, Natural.ONE);

        assertEquals(initialSize + 1, vec.Size().ToLong(),
                "ERRORE: ShiftRight non ha aumentato la size! Manca la chiamata a Expand().");
        assertNull(vec.GetAt(Natural.ZERO), "Posizione 0 deve essere null (il buco)");
        assertEquals("A", vec.GetAt(Natural.ONE), "L'elemento 'A' deve essere stato spostato");
    }

    @Test
    @DisplayName("Check 3b: DynVector ShiftLeft deve chiamare Reduce (diminuire Size)")
    public void testDynVectorAutoReduce() {
        DynVector<String> vec = new DynVector<>();
        vec.InsertAt("A", Natural.ZERO);
        vec.InsertAt("B", Natural.ONE); // {A, B}, Size = 2
        long initialSize = vec.Size().ToLong();

        // ShiftLeft(0, 1) dovrebbe sovrascrivere A con B e DIMINUIRE la size
        // Sposta da indice 1 a indice 0
        vec.ShiftLeft(Natural.ZERO, Natural.ONE);

        assertEquals(initialSize - 1, vec.Size().ToLong(),
                "ERRORE: ShiftLeft non ha diminuito la size! Manca la chiamata a Reduce().");
        assertEquals("B", vec.GetAt(Natural.ZERO), "L'elemento 'B' deve essere ora all'indice 0");
    }

    /* ************************************************************************ */
    /* 4. Test Restituzione Search (Null Safety)                                */
    /* ************************************************************************ */
    @Test
    @DisplayName("Check 4: I metodi Search NON devono mai restituire null")
    public void testSearchReturnsSizeNotNULL() {
        VSortedChain<Integer> vChain = new VSortedChain<>();
        vChain.Insert(10);

        // Cerchiamo qualcosa che non c'è
        Natural resSearch = vChain.Search(99);
        assertNotNull(resSearch, "ERRORE: Search(99) ha restituito null! Deve restituire Size().");
        assertEquals(vChain.Size(), resSearch, "Search fallita deve restituire Size()");

        Natural resPred = vChain.SearchPredecessor(5); // 5 < 10, nessun predecessore
        assertNotNull(resPred, "ERRORE: SearchPredecessor ha restituito null!");
        assertEquals(vChain.Size(), resPred, "SearchPredecessor fallita deve restituire Size()");

        Natural resSucc = vChain.SearchSuccessor(20); // 20 > 10, nessun successore
        assertNotNull(resSucc, "ERRORE: SearchSuccessor ha restituito null!");
        assertEquals(vChain.Size(), resSucc, "SearchSuccessor fallita deve restituire Size()");
    }
}
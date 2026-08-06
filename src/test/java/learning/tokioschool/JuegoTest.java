package learning.tokioschool;

import junit.framework.TestCase;
import java.util.ArrayList;

public class JuegoTest extends TestCase {

    public void testLimpiezaDeBajasEnTurno() {
        ArrayList<Heroe> heroes = new ArrayList<>();
        ArrayList<Bestia> bestias = new ArrayList<>();

        // Creamos un héroe casi muerto y una bestia con vida normal
        Humano heroeMoribundo = new Humano("Boromir", 1, 0);
        Orco orcoFuerte = new Orco("Lurtz", 100, 100);

        heroes.add(heroeMoribundo);
        bestias.add(orcoFuerte);

        // Ejecutamos 1 turno
        Juego.turno(1, heroes, bestias);

        // Verificamos que el héroe murió y fue eliminado de la lista
        assertTrue(heroes.isEmpty());

        // Verificamos que la bestia sigue en la lista
        assertEquals(1, bestias.size());
    }

    public void testEmparejamientoDesigual() {
        ArrayList<Heroe> heroes = new ArrayList<>();
        ArrayList<Bestia> bestias = new ArrayList<>();

        // 3 héroes vs 1 bestia
        heroes.add(new Humano("Aragorn", 100, 10));
        heroes.add(new Elfo("Legolas", 100, 10));
        heroes.add(new Hobbit("Frodo", 100, 10));

        bestias.add(new Orco("Lurtz", 500, 10));

        // Ejecutamos el turno
        Juego.turno(1, heroes, bestias);

        // Verificamos que solo combatió la primera pareja y nadie explotó por IndexOutOfBoundsException
        // (Frodo y Legolas no debieron combatir en este turno)
        assertFalse(heroes.isEmpty());
    }
}
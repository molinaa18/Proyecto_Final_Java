package learning.tokioschool.controlador;

import learning.tokioschool.modelo.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Suite de pruebas unitarias para el controlador principal del juego (MotorBatalla).
 * Evalúa las condiciones de finalización de la partida, la correcta gestión y retirada
 * de las bajas en combate, y la generación precisa de los informes de victoria.
 */
public class MotorBatallaTest {

    private ArrayList<Heroe> ejercitoHeroes;
    private ArrayList<Bestia> ejercitoBestias;

    /**
     * Inicializa las colecciones de combatientes antes de la ejecución de cada prueba
     * para garantizar un entorno de evaluación limpio y aislado.
     */
    @BeforeEach
    public void setUp() {
        ejercitoHeroes = new ArrayList<>();
        ejercitoBestias = new ArrayList<>();
    }

    /**
     * Verifica que el controlador detecte correctamente el fin de la partida
     * desde el inicio cuando una de las facciones carece de efectivos.
     */
    @Test
    public void testIsJuegoTerminadoFaltaDeEfectivos() {
        ejercitoHeroes.add(new Elfo("Legolas", 150, 30));
        MotorBatalla motor = new MotorBatalla(ejercitoHeroes, ejercitoBestias);

        assertTrue(motor.isJuegoTerminado(), "El juego debe declararse terminado si no existen oponentes iniciales.");
    }

    /**
     * Evalúa el procesamiento de las bajas en combate, asegurando que las entidades
     * cuya vida llega a cero sean retiradas de las listas activas en el mismo turno,
     * desencadenando el fin del combate.
     */
    @Test
    public void testMuerteYRetiradaDeBajas() {
        ejercitoHeroes.add(new Humano("Aragorn", 150, 50));
        ejercitoBestias.add(new Orco("Orco Moribundo", 0, 0));

        MotorBatalla motor = new MotorBatalla(ejercitoHeroes, ejercitoBestias);
        motor.ejecutarUnTurno();

        assertFalse(ejercitoHeroes.isEmpty(), "El combatiente vencedor debe permanecer en la lista de activos.");
        assertTrue(ejercitoBestias.isEmpty(), "La entidad con vida nula debe ser retirada de la lista de su facción.");
        assertTrue(motor.isJuegoTerminado(), "El juego debe concluir tras la eliminación del último combatiente enemigo.");
    }

    /**
     * Valida la generación del informe de batalla en un escenario de victoria heroica.
     * Comprueba que se registre correctamente al bando ganador, se liste a sus supervivientes,
     * y se honre de manera exclusiva a los caídos de la facción victoriosa.
     */
    @Test
    public void testInformeBatalla_VictoriaHeroes() {
        ejercitoHeroes.add(new Elfo("Legolas", 150, 30));
        ejercitoHeroes.add(new Humano("Boromir", 0, 40));
        ejercitoBestias.add(new Orco("Lurtz", 0, 40));

        MotorBatalla motor = new MotorBatalla(ejercitoHeroes, ejercitoBestias);
        motor.ejecutarUnTurno();
        String informe = motor.getMensajeVictoria();

        assertTrue(informe.contains("Vencedores: Héroes"), "El informe debe declarar la victoria de los Héroes.");
        assertTrue(informe.contains("Supervivientes: Legolas"), "El superviviente victorioso debe quedar registrado.");
        assertTrue(informe.contains("Boromir"), "La baja de la facción victoriosa debe constar en el informe de caídos.");
        assertFalse(informe.contains("Lurtz"), "Las bajas de la facción derrotada no deben aparecer en el informe de honores.");
    }

    /**
     * Valida la generación del informe de batalla en un escenario de victoria de las bestias,
     * garantizando que el sistema aplica las mismas reglas de registro independientemente del bando.
     */
    @Test
    public void testInformeBatalla_VictoriaBestias() {
        ejercitoHeroes.add(new Hobbit("Frodo", 0, 10));
        ejercitoBestias.add(new Orco("Uglúk", 120, 35));
        ejercitoBestias.add(new Trasgo("Snaga", 0, 15));

        MotorBatalla motor = new MotorBatalla(ejercitoHeroes, ejercitoBestias);
        motor.ejecutarUnTurno();
        String informe = motor.getMensajeVictoria();

        assertTrue(informe.contains("Vencedores: Bestias"), "El informe debe declarar la victoria de las Bestias.");
        assertTrue(informe.contains("Supervivientes: Uglúk"), "La entidad superviviente debe figurar en el registro.");
        assertTrue(informe.contains("Snaga"), "La baja de la facción victoriosa debe ser honrada.");
        assertFalse(informe.contains("Frodo"), "El líder de la facción derrotada no debe aparecer en el registro de caídos.");
    }

    /**
     * Comprueba la lógica de resolución frente a la aniquilación mutua, asegurando
     * que el sistema identifica el empate fatal e informa la ausencia total de supervivientes.
     */
    @Test
    public void testInformeBatalla_AniquilacionMutua() {
        ejercitoHeroes.add(new Humano("Humano Moribundo", 0, 10));
        ejercitoBestias.add(new Orco("Orco Moribundo", 0, 10));

        MotorBatalla motor = new MotorBatalla(ejercitoHeroes, ejercitoBestias);
        motor.ejecutarUnTurno();
        String informe = motor.getMensajeVictoria();

        assertTrue(motor.isJuegoTerminado(), "El juego debe concluir de inmediato ante la falta de ambos ejércitos.");
        assertTrue(informe.contains("Aniquilación mutua"), "El informe debe reflejar el empate destructivo.");
        assertTrue(informe.contains("Todos... No hay superviviente alguno..."), "Se debe mostrar el epílogo narrativo de aniquilación.");
    }
}
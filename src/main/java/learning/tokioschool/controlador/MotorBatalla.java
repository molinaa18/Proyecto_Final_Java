package learning.tokioschool.controlador;

import learning.tokioschool.modelo.*;
import java.util.ArrayList;

/**
 * Controlador principal de la lógica de combate.
 * Gestiona el estado de los ejércitos, la resolución de turnos, el registro de bajas
 * y determina la condición de fin de partida.
 */
public class MotorBatalla {

    private final ArrayList<Heroe> heroes;
    private final ArrayList<Bestia> bestias;
    private int numeroTurno;
    private final ArrayList<Heroe> heroesCaidos;
    private final ArrayList<Bestia> bestiasCaidas;

    public MotorBatalla(ArrayList<Heroe> heroes, ArrayList<Bestia> bestias) {
        this.heroes = heroes;
        this.bestias = bestias;
        this.numeroTurno = 1;
        this.heroesCaidos = new ArrayList<>();
        this.bestiasCaidas = new ArrayList<>();
    }

    /**
     * Calcula y ejecuta un asalto completo de la batalla.
     * Empareja a los combatientes, procesa los ataques, gestiona las bajas
     * y actualiza el estado general de la partida.
     *
     * @return Una cadena de texto con el registro detallado de los eventos del turno.
     */
    public String ejecutarUnTurno() {
        if (isJuegoTerminado()) {
            return getMensajeVictoria();
        }

        StringBuilder log = new StringBuilder();

        log.append("Turno ").append(numeroTurno).append(" [")
                .append(heroes.size()).append(" heroe(s) vs. ")
                .append(bestias.size()).append(" bestia(s)]:\n");

        int parejas = Math.min(heroes.size(), bestias.size());
        for (int i = 0; i < parejas; i++) {
            log.append(combate(i + 1, heroes.get(i), bestias.get(i)));
        }

        // Registro de bajas en sus respectivos cementerios
        for (Heroe h : heroes) {
            if (h.getVida() <= 0) heroesCaidos.add(h);
        }
        for (Bestia b : bestias) {
            if (b.getVida() <= 0) bestiasCaidas.add(b);
        }

        // Retirada de los personajes caídos del campo de combate
        heroes.removeIf(h -> h.getVida() <= 0);
        bestias.removeIf(b -> b.getVida() <= 0);

        log.append("Fin del turno ").append(numeroTurno).append("\n");
        log.append("-------------------------------------------------\n\n");

        numeroTurno++;

        // Anexo del resultado final si la partida concluye en el turno actual
        if (isJuegoTerminado()) {
            if (heroes.isEmpty() && bestias.isEmpty()) {
                log.append("¡La batalla termina en aniquilación mutua!\n");
            } else if (bestias.isEmpty()) {
                log.append("¡VICTORIA DE LOS HÉROES!\n");
            } else {
                log.append("¡VICTORIA DE LAS BESTIAS!\n");
            }
        }

        return log.toString();
    }

    /**
     * Resuelve el enfrentamiento individual entre un héroe y una bestia.
     *
     * @param numCombate El número identificador del enfrentamiento dentro del turno.
     * @param heroe El héroe que participa en el combate.
     * @param bestia La bestia que participa en el combate.
     * @return El registro de los ataques cruzados y el estado resultante de los combatientes.
     */
    private String combate(int numCombate, PJ heroe, PJ bestia) {
        StringBuilder log = new StringBuilder();
        log.append("Combate ").append(numCombate).append(" [")
                .append(heroe.getNombre()).append(" (").append(heroe.getVida()).append(" vida) vs ")
                .append(bestia.getNombre()).append(" (").append(bestia.getVida()).append(" vida)]:\n");

        log.append(heroe.atacar(bestia)).append("\n");
        log.append(bestia.atacar(heroe)).append("\n");

        if (heroe.getVida() <= 0) {
            log.append("¡Muere el ").append(heroe.getClass().getSimpleName()).append(" ").append(heroe.getNombre()).append("!\n");
        }
        if (bestia.getVida() <= 0) {
            log.append("¡Muere el ").append(bestia.getClass().getSimpleName()).append(" ").append(bestia.getNombre()).append("!\n");
        }
        log.append("\n");

        return log.toString();
    }

    /**
     * Evalúa si la batalla ha finalizado por la ausencia de combatientes en alguno de los bandos.
     *
     * @return true si la partida ha terminado, false en caso contrario.
     */
    public boolean isJuegoTerminado() {
        return heroes.isEmpty() || bestias.isEmpty();
    }

    /**
     * Genera el informe de resolución de la partida.
     * Identifica al bando vencedor, lista a los supervivientes y establece el registro de
     * los caídos orientado exclusivamente a la facción ganadora.
     *
     * @return El texto formateado con el informe final.
     */
    public String getMensajeVictoria() {
        StringBuilder informe = new StringBuilder();

        // Determinación del resultado
        if (heroes.isEmpty() && bestias.isEmpty()) {
            informe.append("Vencedores: Ninguno (Aniquilación mutua)\n\n");
        } else if (bestias.isEmpty()) {
            informe.append("Vencedores: Héroes\n\n");
        } else {
            informe.append("Vencedores: Bestias\n\n");
        }

        // Registro de supervivientes
        informe.append("Supervivientes: ");

        ArrayList<String> nombresSupervivientes = new ArrayList<>();
        for (Heroe h : heroes) nombresSupervivientes.add(h.getNombre());
        for (Bestia b : bestias) nombresSupervivientes.add(b.getNombre());

        if (nombresSupervivientes.isEmpty()) {
            informe.append("Ninguno");
        } else {
            informe.append(String.join(", ", nombresSupervivientes));
        }
        informe.append("\n\n");

        // Registro de caídos
        informe.append("Caídos en combate: ");

        ArrayList<String> nombresCaidos = new ArrayList<>();

        if (heroes.isEmpty() && bestias.isEmpty()) {
            nombresCaidos.add("Todos... No hay superviviente alguno...");
        } else if (bestias.isEmpty()) {
            for (Heroe h : heroesCaidos) nombresCaidos.add(h.getNombre());
        } else if (heroes.isEmpty()) {
            for (Bestia b : bestiasCaidas) nombresCaidos.add(b.getNombre());
        }

        if (nombresCaidos.isEmpty()) {
            informe.append("Ninguno");
        } else {
            informe.append(String.join(", ", nombresCaidos));
        }
        informe.append("\n");

        return informe.toString();
    }
}
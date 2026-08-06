package learning.tokioschool;

import java.util.ArrayList;

public class Juego {

    public static void main( String[] args ) {
        ArrayList<Heroe> heroes = new ArrayList<>();
        ArrayList<Bestia> bestias = new ArrayList<>();

        // --- EJÉRCITO DE HÉROES ---
        heroes.add(new Humano("Boromir", 100, 45));
        heroes.add(new Elfo("Legolas", 130, 30));
        heroes.add(new Humano("Aragorn", 150, 40));
        heroes.add(new Humano("Gandalf", 200, 30));
        heroes.add(new Hobbit("Frodo", 40, 40));

        // --- EJÉRCITO DE BESTIAS ---
        bestias.add(new Orco("Lurtz", 200, 60));
        bestias.add(new Orco("Shagrat", 220, 50));
        bestias.add(new Trasgo("Uglúk", 120, 30));
        bestias.add(new Trasgo("Krunk", 100, 30));
        bestias.add(new Trasgo("Mauhúr", 100, 30));

        System.out.println("¡Comienza la batalla por la Tierra Media!" + "\n");
        int numeroTurno = 1;

        // Bucle en el que se ejecutan los turnos hasta que uno de los bandos sea derrotado
        while (!heroes.isEmpty() && !bestias.isEmpty()) {
            turno(numeroTurno, heroes, bestias);
            numeroTurno++;
        }

        // Escenarios de victoria y derrota
        if (heroes.isEmpty()) {
            System.out.println("Los héroes han sido derrotados...");
        }
        if (bestias.isEmpty()) {
            System.out.println("¡Victoria de los héroes!");
            System.out.println("Vuelve la paz a la Tierra Media... Por el momento.");
        }
    }


    static void turno(int turno, ArrayList<Heroe> heroes, ArrayList<Bestia> bestias){
        System.out.println("Turno "+ turno +" [" + heroes.size() + " heroe(s) vs. "
                + bestias.size() + " bestia(s)]:");

        int parejas = Math.min(heroes.size(), bestias.size());
        for (int i = 0; i < parejas; i++) {
            combate(i+1, heroes.get(i), bestias.get(i));
        }

        // --- LIMPIEZA DE BAJAS ---
        heroes.removeIf(h -> h.getVida() <= 0);
        bestias.removeIf(b -> b.getVida() <= 0);

        System.out.println("Fin del turno " + turno);
        System.out.println("-------------------------------------------------" + "\n");
    }

    /**
     * Metodo de cada combate. No imparta el orden, ambos completan su ataque antes de morir.
     * Al final se imprime si alguno o ambos han muerto; al final de turno()
     * se limpian las bajas de las respectivas listas.
     * @param numCombate
     * @param heroe
     * @param bestia
     */
    static void combate(int numCombate, PJ heroe, PJ bestia){
        System.out.println("Combate " + numCombate + " [" + heroe.getNombre() + " (" + heroe.getVida() + " vida) vs "
                + bestia.getNombre() + " (" + bestia.getVida() + " vida)" + "]:");
        heroe.atacar(bestia);
        bestia.atacar(heroe);
        if (heroe.getVida() <= 0) {
            System.out.println("¡Muere el " + heroe.getClass().getSimpleName() + " " + heroe.getNombre() + "!");
        }
        if (bestia.getVida() <= 0) {
            System.out.println("¡Muere el " + bestia.getClass().getSimpleName() + " " + bestia.getNombre() + "!");
        }
        System.out.println("\n");
    }

}

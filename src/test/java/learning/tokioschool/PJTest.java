package learning.tokioschool;

import junit.framework.TestCase;

public class PJTest extends TestCase {

    public void testAtacarSinMod() {
        // Trucamos la tirada del humano para que siempre saque 50
        Humano humano = new Humano("Faramir", 100, 40) {
            @Override
            int calcularAtaque() { return 50; }
        };
        Orco orco = new Orco("Korgoth", 130, 30);

        humano.atacar(orco);

        // Matemáticas: Dado(50) + Mod(0) = 50. Daño = 50 - Armadura(30) = 20.
        // Vida final Orco: 130 - 20 = 110.
        assertEquals(110, orco.getVida());
    }

    public void testAtacarOrco() {
        // Trucamos la tirada del orco a 50
        Orco orco = new Orco("Korgoth", 130, 30) {
            @Override
            int calcularAtaque() { return 50; }
        };
        Humano humano = new Humano("Faramir", 100, 40);

        orco.atacar(humano);

        // Matemáticas: Dado(50) + Mod(10% de 40 = 4) = 54. Daño = 54 - Armadura(40) = 14.
        // Vida final Humano: 100 - 14 = 86.
        assertEquals(86, humano.getVida());
    }

    public void testAtacarElfo() {
        // Trucamos la tirada del elfo a 50
        Elfo elfo = new Elfo("Eldelbar", 90, 40) {
            @Override
            int calcularAtaque() { return 50; }
        };
        Orco orco = new Orco("Korgoth", 130, 30);

        elfo.atacar(orco);

        // Matemáticas: Dado(50) + Mod(10 por ser Orco) = 60. Daño = 60 - Armadura(30) = 30.
        // Vida final Orco: 130 - 30 = 100.
        assertEquals(100, orco.getVida());
    }

    public void testAtacarHobbit() {
        // Trucamos la tirada del hobbit a 50
        Hobbit hobbit = new Hobbit("Sam", 70, 35) {
            @Override
            int calcularAtaque() { return 50; }
        };
        Trasgo trasgo = new Trasgo("Krunk", 80, 20);

        hobbit.atacar(trasgo);

        // Matemáticas: Dado(50) - Mod(5 por miedo al Trasgo) = 45. Daño = 45 - Armadura(20) = 25.
        // Vida final Trasgo: 80 - 25 = 55.
        assertEquals(55, trasgo.getVida());
    }

    // Test extra MUY recomendable: comprobar que la armadura bloquea bien
    public void testAtaqueBloqueadoPorArmadura() {
        // Trucamos la tirada a 10 (muy bajo)
        Humano humano = new Humano("Faramir", 100, 40) {
            @Override
            int calcularAtaque() { return 10; }
        };
        // Orco con mucha armadura
        Orco orco = new Orco("Korgoth", 130, 50);

        humano.atacar(orco);

        // Matemáticas: Dado(10) - Armadura(50) = Daño negativo. El daño final debe ser 0.
        // La vida del Orco NO debe subir a 170, debe quedarse en 130.
        assertEquals(130, orco.getVida());
    }
}
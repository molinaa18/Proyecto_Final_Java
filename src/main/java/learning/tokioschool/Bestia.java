package learning.tokioschool;

import java.util.Random;

abstract class Bestia extends PJ {
    public Bestia(String nombre, int vida, int armadura) {
        super(nombre, vida, armadura);
    }

    @Override
    int calcularAtaque() {
        Random r = new Random();
        int dado = r.nextInt(90);

        return dado;
    }
}

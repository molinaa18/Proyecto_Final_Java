package learning.tokioschool.modelo;

import java.util.Random;

public abstract class Bestia extends PJ {
    public Bestia(String nombre, int vida, int armadura) {
        super(nombre, vida, armadura);
    }

    // El daño base de las bestias es una única tirada de hasta 90 puntos.
    @Override
    protected int calcularAtaque() {
        Random r = new Random();

        return r.nextInt(90);
    }
}

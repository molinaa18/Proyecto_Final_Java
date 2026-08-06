package learning.tokioschool;

import java.util.Random;

abstract class Heroe extends PJ {

    public Heroe(String nombre, int vit, int armadura) {
        super(nombre, vit, armadura);
    }

    @Override
    int calcularAtaque() {
        Random r = new Random();
        int dadoUno = r.nextInt(100);
        int dadoDos = r.nextInt(100);
        return Math.max(dadoUno, dadoDos);
    }

}

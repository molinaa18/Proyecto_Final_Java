package learning.tokioschool.modelo;

import java.util.Random;

public abstract class Heroe extends PJ {

    public Heroe(String nombre, int vit, int armadura) {
        super(nombre, vit, armadura);
    }

    // El daño base de los héroes es la mejor tirada de entre dos dados (100 puntos máximo).
    @Override
    protected int calcularAtaque() {
        Random r = new Random();
        int dadoUno = r.nextInt(100);
        int dadoDos = r.nextInt(100);
        return Math.max(dadoUno, dadoDos);
    }

}

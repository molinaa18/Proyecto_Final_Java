package learning.tokioschool.modelo;

public class Elfo extends Heroe {
    public Elfo(String nombre, int vida, int armadura) {
        super(nombre, vida, armadura);
    }

    // Los elfos añaden 10 de daño extra si su objetivo es un Orco.
    @Override
    protected int modificacionDeRaza(PJ objetivo) {
        int extra = 0;
        if(objetivo instanceof Orco) {
            extra = 10;
        }
        return extra;
    }
}

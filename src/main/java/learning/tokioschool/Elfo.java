package learning.tokioschool;

public class Elfo extends Heroe {
    public Elfo(String nombre, int vida, int armadura) {
        super(nombre, vida, armadura);
    }

    @Override
    public int modificacionDeRaza(PJ objetivo) {
        int extra = 0;
        if(objetivo instanceof Orco) {
            extra = 10;
        }
        return extra;
    }
}

package learning.tokioschool.modelo;

public class Hobbit extends Heroe{
    public Hobbit(String nombre, int vida, int armadura) {
        super(nombre, vida, armadura);
    }

    // El ataque de los hobbits se reduce en 5 si su objetivo es un trasgo.
    @Override
    protected int modificacionDeRaza(PJ objetivo) {
        int extra = 0;
        if(objetivo instanceof Trasgo) {
            extra = -5;
        }
        return extra;
    }

}

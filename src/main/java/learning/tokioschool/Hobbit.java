package learning.tokioschool;

public class Hobbit extends Heroe{
    public Hobbit(String nombre, int vida, int armadura) {
        super(nombre, vida, armadura);
    }

    @Override
    public int modificacionDeRaza(PJ objetivo) {
        int extra = 0;
        if(objetivo instanceof Trasgo) {
            extra = -5;
        }
        return extra;
    }

}

package learning.tokioschool;

public class Orco extends Bestia {

    public Orco(String nombre, int vida, int armadura) {
        super(nombre, vida, armadura);
    }

    @Override
    public int modificacionDeRaza(PJ objetivo) {
        // El orco ignora un 10% de la armadura enemiga.
        // Lo convertimos en daño extra que se sumará a la potencia del ataque.
        int bonusDeDano = (int) (objetivo.getArmadura() * 0.10);
        return bonusDeDano;
    }
}
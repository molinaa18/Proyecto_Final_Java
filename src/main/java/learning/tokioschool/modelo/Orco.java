package learning.tokioschool.modelo;

public class Orco extends Bestia {

    public Orco(String nombre, int vida, int armadura) {
        super(nombre, vida, armadura);
    }

    // Los ataques de los orcos ignoran el 10% de la armadura de su objetivo.
    // Se añade como 0.10 del daño base como bonus
    @Override
    protected int modificacionDeRaza(PJ objetivo) {
        return (int) (objetivo.getArmadura() * 0.10);
    }
}
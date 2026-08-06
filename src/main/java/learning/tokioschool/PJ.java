package learning.tokioschool;

/**
 * Clase de Personaje. En esta se incluyen tanto Heroes como Bestias.
 */
abstract class PJ {
    String nombre;
    int vida;
    int armadura;

    public PJ(String nombre, int vida, int armadura) {
        this.nombre = nombre;
        this.vida = vida;
        this.armadura = armadura;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getVida() {
        return vida;
    }
    public void setVida(int vida) {
        this.vida = vida;
    }
    public int getArmadura() {
        return armadura;
    }
    public void setArmadura(int armadura) {
        this.armadura = armadura;
    }

    /**
     * Metodo principal de ataque. Utiliza los metodos de calcularAtaque y
     * modificacionDeRaza para reducir finalmente la vida del objetivo.
     *
     * @param objetivo
     */
    public void atacar(PJ objetivo) {
        int potenciaAtaque = this.calcularAtaque();
        int modificacionDeRaza = this.modificacionDeRaza(objetivo);

        int potenciaFinal = potenciaAtaque + modificacionDeRaza;

        // Evita que el daño pueda ser negativo
        int danoRecibido = Math.max((potenciaFinal - objetivo.getArmadura()), 0);

        objetivo.setVida(objetivo.getVida() - danoRecibido);

        if (danoRecibido == 0){
            System.out.println("  " + this.nombre + " saca " + potenciaAtaque + ". ¡Ataque bloqueado por la armadura!");
        }
        else {
            System.out.println("  " + this.nombre + " saca " + potenciaAtaque +
                    " y le quita " + danoRecibido + " de vida a " + objetivo.getNombre());
        }

    }

    int calcularAtaque(){
        return 0;
    }

    int modificacionDeRaza (PJ objetivo){
        return 0;
    }


}

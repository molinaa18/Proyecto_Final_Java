package learning.tokioschool.modelo;

/**
 * Clase abstracta base que representa a un personaje en el juego.
 * Define los atributos de estado y los comportamientos básicos comunes
 * para todas las entidades (Héroes y Bestias).
 */
public abstract class PJ {

    protected String nombre;
    protected int vida;
    protected int armadura;

    public PJ(String nombre, int vida, int armadura) {
        this.nombre = nombre;
        this.vida = vida;
        this.armadura = armadura;
    }

    public String getNombre() {
        return nombre;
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

    /**
     * Ejecuta la secuencia de ataque contra un objetivo.
     * Calcula la potencia ofensiva base y los modificadores de raza para
     * determinar el daño final, reduciendo la vida del objetivo en consecuencia.
     *
     * @param objetivo El personaje que recibe el ataque.
     * @return Una cadena de texto con la narración de las acciones y resultados del asalto.
     */
    public String atacar(PJ objetivo) {
        int potenciaAtaque = this.calcularAtaque();
        int modificacionDeRaza = this.modificacionDeRaza(objetivo);

        int potenciaFinal = potenciaAtaque + modificacionDeRaza;

        // Garantiza que la reducción de vida por el bloqueo de armadura nunca sea negativa
        int danoRecibido = Math.max((potenciaFinal - objetivo.getArmadura()), 0);

        objetivo.setVida(objetivo.getVida() - danoRecibido);

        // Retorna el registro del combate detallado para su representación en la vista
        if (danoRecibido == 0){
            return "    " + this.nombre + " saca " + potenciaAtaque + ". ¡Ataque bloqueado por la armadura!";
        } else {
            return "    " + this.nombre + " saca " + potenciaAtaque +
                    " y le quita " + danoRecibido + " de vida a " + objetivo.getNombre();
        }
    }

    /**
     * Calcula el valor base del ataque.
     * Pensado para ser sobrescrito por las clases hijas según las mecánicas de dados de su facción.
     *
     * @return El valor numérico del ataque calculado.
     */
    protected int calcularAtaque() {
        return 0;
    }

    /**
     * Calcula la bonificación o penalización de daño en función de la raza del atacante y el objetivo.
     *
     * @param objetivo El personaje contra el que se evalúa el modificador.
     * @return El valor numérico del modificador de ataque.
     */
    protected int modificacionDeRaza(PJ objetivo) {
        return 0;
    }

    /**
     * Proporciona una representación en texto del personaje diseñada para componentes visuales.
     * Formato: "Nombre - Clase (X VIT, Y ARM)"
     *
     * @return La cadena formateada con los atributos clave del personaje.
     */
    @Override
    public String toString() {
        return nombre + " - " + getClass().getSimpleName() + " (" + vida + " VIT, " + armadura + " ARM)";
    }
}
package learning.tokioschool.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Suite de pruebas unitarias para la jerarquía de entidades (PJ) y sus especializaciones.
 * Evalúa la correcta instanciación, asignación de atributos iniciales,
 * la estructura de herencia entre facciones y la representación formateada en texto.
 */
public class PJTest {

    /**
     * Verifica que la instanciación de entidades concrete la asignación
     * correcta de los atributos iniciales de nombre, vida y armadura.
     */
    @Test
    public void testCreacionYAtributosIniciales() {
        Elfo legolas = new Elfo("Legolas", 150, 30);
        Orco lurtz = new Orco("Lurtz", 140, 40);

        assertEquals("Legolas", legolas.getNombre(), "El nombre del elfo debe coincidir con el asignado.");
        assertEquals(150, legolas.getVida(), "La vida inicial del elfo debe coincidir con la asignada.");
        assertEquals(40, lurtz.getArmadura(), "La armadura del orco debe coincidir con la asignada.");
    }

    /**
     * Comprueba la correcta jerarquía de herencia y el polimorfismo de las subclases,
     * asegurando la pertenencia a sus facciones correspondientes.
     */
    @Test
    public void testHerenciaYPolimorfismo() {
        PJ hobbit = new Hobbit("Frodo", 80, 10);
        PJ trasgo = new Trasgo("Snaga", 90, 15);

        assertInstanceOf(Heroe.class, hobbit, "Un Hobbit debe ser instancia de Heroe.");
        assertInstanceOf(Bestia.class, trasgo, "Un Trasgo debe ser instancia de Bestia.");
    }

    /**
     * Valida que la representación en cadena de texto (toString) contenga
     * los datos esenciales del personaje formateados para su representación gráfica.
     */
    @Test
    public void testFormatoToString() {
        Humano boromir = new Humano("Boromir", 140, 40);

        String textoLista = boromir.toString();

        assertTrue(textoLista.contains("Boromir"), "La representación debe incluir el nombre del personaje.");
        assertTrue(textoLista.contains("Humano"), "La representación debe incluir el tipo de raza.");
        assertTrue(textoLista.contains("140"), "La representación debe incluir el valor de vida.");
        assertTrue(textoLista.contains("40"), "La representación debe incluir el valor de armadura.");
    }
}
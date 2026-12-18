import junit.framework.TestCase;
import org.junit.Test;

public class JuegoAhorcadoTest extends TestCase {

    private JuegoAhorcado juegoAleatorio;
    private JuegoAhorcado juegoConPalabra;

    public JuegoAhorcadoTest(String testName) {
        super(testName);
    }

    protected void setUp() throws Exception {
        super.setUp();
        juegoAleatorio = new JuegoAhorcado();
        juegoConPalabra = new JuegoAhorcado("JAVA");
    }

    public void tearDown() throws Exception {
        super.tearDown();
        juegoAleatorio = null;
        juegoConPalabra = null;
    }


// ---------------------------- TESTS  V1.O -------------------------------

    public void testSeleccionPalabraYGuionesV1(){
        assertNotNull(juegoAleatorio.getPalabraSecreta());  // Verifica que la palabra secreta no sea nula
        assertTrue(juegoAleatorio.getPalabraSecreta().length() > 0); // Verifica que la palabra secreta tenga longitud mayor a 0
        assertEquals(juegoAleatorio.getPalabraSecreta().length(), juegoAleatorio.getProgreso().length); // Verifica que la longitud del progreso sea igual a la longitud de la palabra secreta
        for (char c : juegoAleatorio.getProgreso()) { // Verifica que todos los caracteres en el progreso sean guiones bajos
            assertEquals('_', c);
        }
        assertEquals(0, juegoAleatorio.getErrores()); // Verifica que el número de errores inicial sea 0
    }

    public void testAdivinarLetraDestapaTodasPosiciones(){
        boolean acierto = juegoConPalabra.adivinarLetra('A');
        assertTrue(acierto); // Verifica que la letra 'A' esté en la palabra
        assertEquals("_A_A", String.valueOf(juegoConPalabra.getProgreso())); // Verifica que el progreso sea "_A_A"
        assertEquals("_ A _ A", String.valueOf(juegoConPalabra.getProgresoConEspacios())); // Verifica que el progreso con espacios sea "_ A _ A"
        assertEquals(0, juegoConPalabra.getErrores()); // Verifica que el número de errores siga siendo 0
    }

    public void testVictoriaAlAdivinarPalabraCompleta(){
        juegoConPalabra.adivinarLetra('J');
        juegoConPalabra.adivinarLetra('A');
        juegoConPalabra.adivinarLetra('V');
        assertTrue(juegoConPalabra.haTerminado()); // Verifica que el juego haya terminado
        assertEquals("JAVA", juegoConPalabra.getPalabraSecreta()); // Verifica que la palabra secreta sea "JAVA"
        assertTrue(juegoConPalabra.hasGanado()); // Verifica que el jugador haya ganado
        assertFalse(juegoConPalabra.hasPerdido()); // Verifica que el jugador no haya perdido
    }

    public void testDerrotaTrasSeisFallos(){
        juegoConPalabra.adivinarLetra('B');
        juegoConPalabra.adivinarLetra('C');
        juegoConPalabra.adivinarLetra('D');
        juegoConPalabra.adivinarLetra('E');
        juegoConPalabra.adivinarLetra('F');
        juegoConPalabra.adivinarLetra('G');
        assertEquals(6, juegoConPalabra.getErrores()); // Verifica que el número de errores sea 6
        assertTrue(juegoConPalabra.hasPerdido()); // Verifica que el jugador haya perdido
        assertTrue(juegoConPalabra.haTerminado()); // Verifica que el juego haya terminado
    }


    // ---------------------------- TESTS  V1.1 -------------------------------

    public void testConstructorPalabraPersonalizada(){
        JuegoAhorcado juegoConPalabra = new JuegoAhorcado("ahorcado");
        assertEquals("AHORCADO", juegoConPalabra.getPalabraSecreta()); // Verifica que la palabra secreta sea "AHORCADO"
        assertEquals("________", String.valueOf(juegoConPalabra.getProgreso())); // Verifica que el progreso inicial sea "________"
        for (char c : juegoConPalabra.getProgreso()) { // Verifica que todos los caracteres en el progreso sean guiones bajos
            assertEquals('_', c);
        }
        assertEquals(0, juegoConPalabra.getErrores()); // Verifica que el número de errores inicial sea 0
    }

    public void testLetraRepetidaNoConsumeIntento(){
        juegoConPalabra.adivinarLetra('Z');
        assertEquals(1, juegoConPalabra.getErrores()); // Verifica que el número de errores sea 1
        assertTrue(juegoConPalabra.yaIntentada('Z')); // Verifica que la letra 'Z' haya sido intentada

        juegoConPalabra.adivinarLetra('Z'); // Intentar adivinar la misma letra nuevamente
        assertEquals(1, juegoConPalabra.getErrores()); // Verifica que el número de errores siga siendo 1

        assertTrue(juegoConPalabra.adivinarLetra('A')); 
        juegoConPalabra.adivinarLetra('A'); // Repetir una letra correcta tampoco debe sumar error
        assertEquals(1, juegoConPalabra.getErrores()); // Verifica que el número de errores siga siendo 1
    }
}
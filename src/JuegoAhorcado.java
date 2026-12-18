

public class JuegoAhorcado {

    private static final String[] PALABRAS = {"PROGRAMACION", "JAVA", "AHORCADO", "COMPUTADORA", "DEVELOPER", "ALGORITMO", "VARIABLE", "FUNCION", "OBJETO", "CLASE", "METODO", "INTERFAZ", "HERENCIA", "POLIMORFISMO", "ENCAPSULAMIENTO", "ABSTRACCION", "CONSTRUCTOR", "EXCEPCION", "ARRAY", "LISTA"};
    public static final int MAX_ERRORES = 6;

    private String palabraSecreta;
    private char[] progreso;
    private int errores;
    private char[] letrasIntentadas;
    private int indiceLetrasIntentadas;
    
    public JuegoAhorcado() {
        this.palabraSecreta = seleccionarPalabraAleatoria();
        this.progreso = new char[palabraSecreta.length()];
        this.errores = 0;
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }
        this.letrasIntentadas = new char[27]; // Para almacenar letras intentadas
        this.indiceLetrasIntentadas = 0;
    }

    public JuegoAhorcado(String palabraSecreta) {
        this.palabraSecreta = palabraSecreta.toUpperCase();
        this.progreso = new char[palabraSecreta.length()];
        this.errores = 0;
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }
        this.letrasIntentadas = new char[27]; // Para almacenar letras intentadas
        this.indiceLetrasIntentadas = 0;
    }

    private String seleccionarPalabraAleatoria() {
        int indice = (int) (Math.random() * PALABRAS.length);
        return PALABRAS[indice];
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }

    public char[] getProgreso() {
        return progreso;
    }

    public String getProgresoConEspacios() {
        return String.valueOf(progreso).replace("", " ").trim();
    }
    
    public boolean adivinarLetra(char letra) {
        letra = Character.toUpperCase(letra);
        if(yaIntentada(letra)) {
            return false; // La letra ya fue intentada
        }
        if(indiceLetrasIntentadas < letrasIntentadas.length) {
            letrasIntentadas[indiceLetrasIntentadas++] = letra;
        }
        boolean acierto = false;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letra) {
                progreso[i] = letra;
                acierto = true;
            }
        }
        if(!acierto && errores < MAX_ERRORES) {
            errores++;
        }
        return acierto;
    }

    public int getErrores() {
        return errores;
    }

    public int getIntentosRestantes() {
        return MAX_ERRORES - errores;
    }

    public boolean hasGanado() {
        return palabraSecreta.equals(String.valueOf(progreso));
    }

    public boolean hasPerdido() {
        return errores >= MAX_ERRORES;
    }

    public boolean haTerminado() {
        return hasGanado() || hasPerdido();
    }

    public boolean yaIntentada(char letra) {
        letra = Character.toUpperCase(letra);
        for(int i = 0; i < indiceLetrasIntentadas; i++) {
            if(letrasIntentadas[i] == letra) {
                return true;
            }
        }
        return false;
    }

}
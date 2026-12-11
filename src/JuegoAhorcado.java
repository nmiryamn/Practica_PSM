

public class JuegoAhorcado {

    private static final String[] PALABRAS = {"PROGRAMACION", "JAVA", "AHORCADO", "COMPUTADORA", "DEVELOPER", "ALGORITMO", "VARIABLE", "FUNCION", "OBJETO", "CLASE", "METODO", "INTERFAZ", "HERENCIA", "POLIMORFISMO", "ENCAPSULAMIENTO", "ABSTRACCION", "CONSTRUCTOR", "EXCEPCION", "ARRAY", "LISTA"};

    private String palabraSecreta;
    private char[] progreso;
    
    public JuegoAhorcado() {
        this.palabraSecreta = seleccionarPalabraAleatoria();
        this.progreso = new char[palabraSecreta.length()];
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }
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
        boolean acierto = false;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letra) {
                progreso[i] = letra;
                acierto = true;
            }
        }
        return acierto;
    }

}
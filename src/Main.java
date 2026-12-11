
public class Main {
    public static void main(String[] args) {
        JuegoAhorcado juego = new JuegoAhorcado();
        System.out.println("Palabra secreta: " + juego.getPalabraSecreta());
        System.out.println("Progreso inicial: " + String.valueOf(juego.getProgreso()));
    }
}
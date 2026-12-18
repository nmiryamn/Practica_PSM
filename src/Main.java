import java.util.Scanner;
import java.io.Console;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        JuegoAhorcado juego;
        
        System.out.println("¡Bienvenido al JUEGO DEL AHORCADO!");
        System.out.println("1. Un jugador (contra la máquina)");
        System.out.println("2. Dos jugadores (uno introduce la palabra y el otro la adivina)");
        System.out.print("Elige un modo de juego (1 o 2): ");
        String opcion = leerLinea(scanner).trim();

        if (opcion.equals("2")) {
            jugarDosJugadores(scanner);
        }
        else {
            juego = new JuegoAhorcado();
            jugarPartida(juego, scanner);
        }

        scanner.close();
    }

    private static void jugarPartida(JuegoAhorcado juego, Scanner scanner) {

        System.out.println("\nLa palabra secreta tiene " + juego.getPalabraSecreta().length() + " letras.");
        System.out.println("Palabra: " + juego.getProgresoConEspacios());
        DibujoAhorcado.mostrar(juego.getErrores());

        while(!juego.haTerminado()) {
            System.out.print("Introduce una letra (o 0 para salir): ");
            String input = leerLinea(scanner).toUpperCase().trim();
            
            if(input.equals("0")) {
                System.out.println("Ronda cancelada");
                break;
            }

            if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
                System.out.println("Por favor, introduce una sola letra.");
                continue;
            }

            char letra = input.charAt(0);
            boolean acierto = juego.adivinarLetra(letra);

            if (acierto) {
                System.out.println("¡Correcto!");
            } else {
                System.out.println("Incorrecto.");
            }

            System.out.println("Palabra: " + juego.getProgresoConEspacios());
            DibujoAhorcado.mostrar(juego.getErrores());
            System.out.println("Errores: " + juego.getErrores() + " / " + JuegoAhorcado.MAX_ERRORES);
        }

        if (juego.hasGanado()) {
            System.out.println("¡Felicidades! Has adivinado la palabra: " + juego.getPalabraSecreta());
        } else if (juego.hasPerdido()) {
            System.out.println("Has perdido. Se agotaron los " + JuegoAhorcado.MAX_ERRORES + " intentos. La palabra era: " + juego.getPalabraSecreta());
        }

    }

    private static void jugarDosJugadores(Scanner scanner) {
        System.out.print("Nombre del Jugador 1: ");
        String jugador1 = leerLinea(scanner).trim();
        if(jugador1.isEmpty()) {
            jugador1 = "Jugador 1";
        }
        System.out.print("Nombre del Jugador 2: ");
        String jugador2 = leerLinea(scanner).trim();
        if(jugador2.isEmpty()) {
            jugador2 = "Jugador 2";
        }

        int ronda = 1;
        while (true) {
            String jugadorPropone = (ronda % 2 == 1) ? jugador1 : jugador2;
            String jugadorAdivina = (ronda % 2 == 1) ? jugador2 : jugador1;

            System.out.println("\n----- Ronda " + ronda + " -----");
            System.out.println("Propone palabra: " + jugadorPropone + " | Adivina palabra: " + jugadorAdivina);

            String palabraSecreta = pedirPalabraSecreta(scanner, jugadorPropone);
            JuegoAhorcado juego = new JuegoAhorcado(palabraSecreta);
            jugarPartida(juego, scanner);

            System.out.print("¿Jugar otra ronda alternando el rol? (s/n): ");
            String respuesta = leerLinea(scanner).trim().toLowerCase();
            if (!respuesta.equals("s")) {
                break;
            }
            ronda++;
        }

    }

    private static String pedirPalabraSecreta(Scanner scanner, String jugadorPropone) {
        Console console = System.console();
        String palabra;
        while (true) {
            System.out.print(jugadorPropone + ", introduce la palabra secreta (solo letras, sin espacios): ");
            if(console == null) {
                palabra = leerLinea(scanner).toUpperCase().trim();
                for (int i = 0; i < 40; i++) {
                    System.out.println();
                }
            } else {
                palabra = new String(console.readPassword()).toUpperCase().trim();
            }
            if (palabra.matches("[A-Z]+")) {
                break;
            } else {
                System.out.println("Palabra inválida. Debe contener solo letras y no tener espacios.");
            }
        }
        return palabra;
    }

    private static String leerLinea(Scanner scanner) {
        Console console = System.console();
        if (console != null) {
            return console.readLine();
        } else {
            return scanner.nextLine();
        }
    }
}
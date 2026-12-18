import java.util.Scanner;
import java.io.Console;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        JuegoAhorcado juego;
        
        System.out.println("\n===============================");
        System.out.println("      JUEGO DEL AHORCADO");
        System.out.println("===============================");
        System.out.println("1. Un jugador (contra la máquina)");
        System.out.println("2. Dos jugadores (mejor de 5 partidas)\n");
        String opcion;
        
        while(true){
            System.out.print("Elige un modo de juego (1 o 2): ");
            opcion = leerLinea(scanner).trim();
            if(opcion.equals("1") || opcion.equals("2")) {
                break;
            } else {
                System.out.println("Opción inválida. Por favor, introduce 1 o 2.");
            }
        } 
        
        if (opcion.equals("2")) {
            jugarDosJugadores(scanner);
        }
        else {
            juego = new JuegoAhorcado();
            jugarPartida(juego, scanner);
        }

        scanner.close();
    }

    private static int jugarPartida(JuegoAhorcado juego, Scanner scanner) {

        System.out.println("\nLa palabra secreta tiene " + juego.getPalabraSecreta().length() + " letras.");
        System.out.println("Palabra: " + juego.getProgresoConEspacios());
        DibujoAhorcado.mostrar(juego.getErrores());

        while(!juego.haTerminado()) {
            System.out.print("Introduce una letra (o 0 para salir): ");
            String input = leerLinea(scanner).toUpperCase().trim();
            
            if(input.equals("0")) {
                System.out.println("Has decidido salir del juego. La palabra secreta era: " + juego.getPalabraSecreta());
                return -1; 
            }

            if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
                System.out.println("Por favor, introduce una sola letra.");
                continue;
            }

            char letra = input.charAt(0);
            if(juego.yaIntentada(input.charAt(0))) {
                System.out.println("Ya has intentado esa letra. Intenta con otra.");
                continue;
            }
            boolean acierto = juego.adivinarLetra(letra);

            if (acierto) {
                System.out.println("\n¡Correcto!");
            } else {
                System.out.println("\nIncorrecto.");
            }

            System.out.println("Palabra: " + juego.getProgresoConEspacios());
            DibujoAhorcado.mostrar(juego.getErrores());
            System.out.println("Errores: " + juego.getErrores() + " / " + JuegoAhorcado.MAX_ERRORES + "\n");
        }

        if (juego.hasGanado()) {
            System.out.println("¡Felicidades! Has adivinado la palabra: " + juego.getPalabraSecreta());
            return 1; // Ganó
        } else {
            System.out.println("Has perdido. Se agotaron los " + JuegoAhorcado.MAX_ERRORES + " intentos. La palabra era: " + juego.getPalabraSecreta());
            return 0; // Perdió
        }
    }

    private static void jugarDosJugadores(Scanner scanner) {
        System.out.println();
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

        final int MAX_PARTIDAS = 5;
        final int VICTORIAS_PARA_GANAR = 3;
        int victoriasJugador1 = 0;
        int victoriasJugador2 = 0;

        System.out.println("\n---- ¡JUEGO AL MEJOR DE " + MAX_PARTIDAS + " PARTIDAS! ----");

        for(int ronda = 1; ronda <= MAX_PARTIDAS && victoriasJugador1 < VICTORIAS_PARA_GANAR && victoriasJugador2 < VICTORIAS_PARA_GANAR; ronda++) {
            boolean proponeJ1 = (ronda % 2 == 1);
            String jugadorPropone = proponeJ1 ? jugador1 : jugador2;
            String jugadorAdivina = proponeJ1 ? jugador2 : jugador1;

            System.out.println("\n---------- Ronda " + ronda + " de " + MAX_PARTIDAS + " ----------");
            System.out.println("Propone palabra: " + jugadorPropone + " | Adivina: " + jugadorAdivina + "\n");

            String palabraSecreta = pedirPalabraSecreta(scanner, jugadorPropone);
            JuegoAhorcado juego = new JuegoAhorcado(palabraSecreta);
            int resultado = jugarPartida(juego, scanner);

            if (resultado == -1){
                System.out.println("Ronda cancelada.");
                return;
            }

            boolean ganaJugAdivina = (resultado == 1);
            boolean puntoJ1 = (ganaJugAdivina && !proponeJ1) || (!ganaJugAdivina && proponeJ1);

            if(puntoJ1) {
                victoriasJugador1++;
                System.out.println("Punto para "+ jugador1 + "!");
            } else {
                victoriasJugador2++;
                System.out.println("Punto para "+ jugador2 + "!");
            }

            System.out.println("Marcador: " + jugador1 + " " + victoriasJugador1 + " - " + jugador2 + " " + victoriasJugador2);
            
        }

        System.out.println("\n===============================");
        System.out.println("        RESULTADO FINAL");
        System.out.println("===============================");
        System.out.println(jugador1 + ": " + victoriasJugador1 + "  |  " + jugador2 + ": " + victoriasJugador2);
        String ganador = (victoriasJugador1 > victoriasJugador2) ? jugador1 : jugador2;
        System.out.println("¡El ganador es: " + ganador + "!\n");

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
            if (palabra.matches("[A-ZÑ]+")) {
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
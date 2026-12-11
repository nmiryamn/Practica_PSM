import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        JuegoAhorcado juego = new JuegoAhorcado();
        
        System.out.println("¡Bienvenido al juego del Ahorcado!");
        System.out.println("La palabra secreta tiene " + juego.getPalabraSecreta().length() + " letras.");
        System.out.println("Palabra: " + juego.getProgresoConEspacios());

        while(true){
            System.out.print("Introduce una letra (o 0 para salir): ");
            String input = scanner.nextLine().toUpperCase();
            
            if(input.equals("0")) {
                System.out.println("Gracias por jugar. ¡Hasta luego!");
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

        }

        scanner.close();
    }
}
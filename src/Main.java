import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        // Bucle del menu pricipal
        do {
            System.out.println("== \nSORTEO AMIGO INVISIBLE ==");
            System.out.println("1. Empezar sorteo");
            System.out.println("2. Salir");
            System.out.print("Elige una opcion");

            try {
                opcion = Integer.parseInt(teclado.nextLine());
            } catch (Exception e) {
                System.out.println("Error: Introduce un numero valido");
                opcion = 0;
            }

            if (opcion == 1) {
                iniciarSorteo(teclado);
            } else if (opcion == 2) {
                System.out.println("Cerrando programa...");
            } else {
                System.out.println("Opcion incorrecta.");
            }
        } while(opcion!= 2);
    }

        public static void iniciarSorteo(Scanner teclado) {
    System.out.println("Cargando juego...");}
}

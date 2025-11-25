import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        // Bucle del menu pricipal
        do {
            System.out.println("==\nSORTEO AMIGO INVISIBLE ==");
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
    int numPersonas = 0;

    // al menos dos personas.
     do {
         System.out.print("\n¿Cuantas personas van a participar? (Minimo deberán de ser 2 ): ");
         try {
             numPersonas = Integer.parseInt(teclado.nextLine());
         } catch (NumberFormatException e) {
             System.out.println("Introduce un numero entero, por favor.");
             numPersonas = 0;
         }
         if (numPersonas < 2 && numPersonas != 0) {
             System.out.println("Error: Necesitas mínimo 2 personas para jugar.");
         }
     } while (numPersonas < 2);

     String[] participantes = new String[numPersonas];

    System.out.println("Introduce los nombres:");
    int guardados = 0;

    while (guardados < numPersonas) {
        System.out.println("Nombre"+ (guardados+ 1 ) + ":" );
        String nombre = teclado.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("No puedes dejar el nombre vacio.");
            continue;
        }

            boolean existe = false;
            for (int i = 0; i< guardados; i++) {
            if (participantes[i].equalsIgnoreCase(nombre)) {
                existe = true;
                break;
            }
        }
        if(existe) {
            System.out.println("Ese nombre ya esta registrado.");
        } else {
            participantes[guardados]=nombre;
            guardados++;

            }
        }


    System.out.println("\nMezclando nombres...");

    for (int i = 0; i < participantes.length; i++) {
        int aleatorio = (int) (Math.random() * participantes.length);

        String aux= participantes[i];
        participantes[i] = participantes[aleatorio];
        participantes[aleatorio] = aux;
    }

    System.out.println("\n---- RESULTADOS ----");
    for (int i = 0; i < participantes.length; i++) {
    int indiceRegalo = (i + 1) % participantes.length;
    System.out.println(participantes[i] + "-> le regala a ->" + participantes[indiceRegalo]);
        }

    System.out.println("----------------------");
    }

}





















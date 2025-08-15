import java.util.Scanner;

//Iosef Suárez Gil 2021691
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            // Mostrar el menú
            System.out.println("Seleccione una opción:");
            System.out.println("1. Ver si el número es par o impar");
            System.out.println("2. Ver si el número es primo");
            System.out.println("3. Ver un número entre 1 y 10");
            System.out.println("4. De grados Celsius a Fahrenheit");
            System.out.println("5. Salir");
            System.out.print("Ingrese una opcion ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese un número: ");
                    int numero = scanner.nextInt();
                    if (numero % 2 == 0) {
                        System.out.println("El número " + numero + " es par.");
                    } else {
                        System.out.println("El número " + numero + " es impar.");
                    }
                    break;
                case 2:
                    System.out.print("Ingrese un número: ");
                    int num = scanner.nextInt();
                    int contador = 0;

                    for (int i = 1; i <= num; i++) {
                        if (num % i == 0) {
                            contador++;
                        }
                    }

                    if (contador == 2) {
                        System.out.println(num + " es primo");
                    } else {
                        System.out.println(num + " no es primo");
                    }
                    break;
                case 3:
                    int numeroSecreto = (int) (Math.random() * 10) + 1;
                    int intento = scanner.nextInt();
                    boolean adivinado = false;

                    System.out.println("He pensado en un número entre 1 y 10. Intenta adivinarlo.");
                    while (!adivinado) {
                        System.out.print("Introduce tu intento: ");
                        intento = scanner.nextInt();
                        if (intento < numeroSecreto) {
                            System.out.println("Demasiado bajo. Intenta de nuevo.");
                        } else if (intento > numeroSecreto) {
                            System.out.println("Demasiado alto. Intenta de nuevo.");
                        } else {
                            System.out.println("¡Felicidades! Adivinaste el número.");
                            adivinado = true;
                        }
                    }
                    break;
                case 4:
                    System.out.print("Ingrese la temperatura en grados Celsius: ");
                    double celsius = scanner.nextDouble();
                    double fahrenheit = (celsius * 9/5) + 32;
                    System.out.println(celsius + " grados Celsius son " + fahrenheit + " grados Fahrenheit.");
                    break;
                case 5:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida, por favor intente nuevamente.");
            }
        } while (opcion != 5);

        scanner.close();
    }
}

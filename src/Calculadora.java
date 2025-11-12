import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        // Creamos un objeto Scanner para capturar la entrada del usuario
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el primer número:");
        int a = sc.nextInt(); // Captura el primer número

        System.out.println("Ingrese el segundo número:");
        int b = sc.nextInt(); // Captura el segundo número

        System.out.println("Seleccione una operación: suma, resta o multiplicacion");
        String op = sc.next(); // Captura la operación deseada

        // Estructura de control para decidir qué operación realizar
        switch (op) {
            case "suma":
                System.out.println("Resultado: " + (a + b));
                break;
            case "resta":
                System.out.println("Resultado: " + (a - b));
                break;
            case "multiplicacion":
                System.out.println("Resultado: " + (a * b));
                break;
            default:
                System.out.println("Operación no válida.");
        }

        // Cerramos el objeto Scanner
        sc.close();
    }
}


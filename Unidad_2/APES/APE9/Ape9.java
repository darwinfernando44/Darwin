import java.util.Scanner;

public class Ape9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n1. Ingresar Coordenadas \n2. Salir");
            System.out.print("Elija una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1) {
                System.out.print("Ingrese sus puntos ( x;y ), para finalizar escriba  'salir': ");
                String cad = sc.nextLine().trim();

                if (cad.equalsIgnoreCase("salir")) {
                    opcion = 2;
                    break;
                }
                if (cad.startsWith("(") && cad.endsWith(")")) {
                    cad = cad.substring(1, cad.length() - 1).trim();
                }
                int sep = cad.indexOf(";");
                if (sep == -1) {
                    sep = cad.indexOf(",");
                }
                if (sep != -1) {
                    String parteX = cad.substring(0, sep).replace("(", "").trim();
                    String parteY = cad.substring(sep + 1).replace(")", "").trim();
                    double x = Double.parseDouble(parteX);
                    double y = Double.parseDouble(parteY);
                    System.out.println("Valor x= " + x);
                    System.out.println("Valor y= " + y);
                    double tamanio = Math.sqrt((x * x) + (y * y));
                    System.out.println("El tamanio es: " + tamanio);

                    if (x > 0 && y > 0) {
                        double rumbo = Math.toDegrees(Math.atan(x / y));
                        System.out.println("Coordenada Geografica: (" + tamanio + " N " + rumbo + "º E)");
                    } else if (x < 0 && y > 0) {
                        double rumbo = Math.toDegrees(Math.atan(Math.abs(x) / y));
                        System.out.println("Coordenada Geografica: (" + tamanio + " N " + rumbo + "º O)");
                    } else if (x < 0 && y < 0) {
                        double rumbo = Math.toDegrees(Math.atan(Math.abs(x) / Math.abs(y)));
                        System.out.println("Coordenada Geografica: (" + tamanio + " S " + rumbo + "º O)");
                    } else if (x > 0 && y < 0) {
                        double rumbo = Math.toDegrees(Math.atan(x / Math.abs(y)));
                        System.out.println("Coordenada Geografica: (" + tamanio + " S " + rumbo + "º E)");
                    } else if (x == 0 && y > 0) {
                        System.out.println("Coordenada Geografica: (" + tamanio + " N, 0.0º)");
                    } else if (x == 0 && y < 0) {
                        System.out.println("Coordenada Geografica: (" + tamanio + " S, 0.0º)");
                    } else if (y == 0 && x > 0) {
                        System.out.println("Coordenada Geografica: (" + tamanio + " E, 90.0º)");
                    } else if (y == 0 && x < 0) {
                        System.out.println("Coordenada Geografica: (" + tamanio + " O, 90.0º)");
                    } else {
                        System.out.println("Coordenada Geografica: Origen (0.0)");
                    }
                } else {
                    System.out.println("Los datos ingresados son invalidos, el formato correcto es (x; y)");
                }
            } else if (opcion != 2) {
                System.out.println("Opcion no valida. Intente de nuevo.");
            }
        } while (opcion != 2);
        System.out.println("Fin del programa");
        sc.close();
    }
}
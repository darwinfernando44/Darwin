import java.util.Scanner;

public class Ape10 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int clientes, producto, cantidad;
        String nombre;
        Float precio, subtotal, totalRecaudado = 0.0f;

        System.out.print("Ingrese la cantidad de clientes: ");
        clientes = sc.nextInt();

        for (int i = 1; i <= clientes; i++) {
            System.out.print("Ingrese el nombre: ");
            nombre = sc.next();
            System.out.println("Los productos cuestan: ");
            System.out.println("1. Cafe $1.50");
            System.out.println("2. Sandwich  $2.50");
            System.out.println("3. Jugo natural  $2.00");
            System.out.print("Seleccione el producto: ");
            producto = sc.nextInt();

            while (producto < 1 || producto > 3) {
                System.out.print("Dene ingresar un producto valido : ");
                producto = sc.nextInt();
            }
            System.out.print("Ingrese la cantidad: ");
            cantidad = sc.nextInt();

            if (producto == 1) {
                precio = 1.50f;
            } else if (producto == 2) {
                precio = 2.50f;
            } else {
                precio = 2.00f;
            }
            subtotal = precio * cantidad;
            totalRecaudado = totalRecaudado + subtotal;
            System.out.println("Señor/a  " + nombre);
            System.out.println("Valor a pagar: " + subtotal);
        }
        System.out.println("total recaudado  " + totalRecaudado);

        sc.close();
    }
}
    

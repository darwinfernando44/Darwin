import java.util.Scanner;

public class Eje20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int REGISTROS_POR_PRODUCTO = 20;
        int productos, p, r, stock, rechazosProd;
        int sumaProd, maxProd, minProd;
        double promProd;
        int agoProd, bajProd, optProd, excProd;
        int totalValidos, totalRechazos, sumaGeneral;
        int maxGeneral, minGeneral;
        int totalAgo, totalBaj, totalOpt, totalExc;
        double promGeneral;
        String clasificacionFinal;
        int opcionSalida;
        do {
            System.out.print("Ingrese la cantidad de productos a procesar (>= 1): ");
            productos = Integer.parseInt(sc.nextLine().trim());
            while (productos < 1) {
                System.out.print("Cantidad invalida. Ingrese 1 o mas productos: ");
                productos = Integer.parseInt(sc.nextLine().trim());
            }
            totalValidos = 0;
            totalRechazos = 0;
            sumaGeneral = 0;
            maxGeneral = -1;
            minGeneral = 999999;
            totalAgo = totalBaj = totalOpt = totalExc = 0;
            for (p = 1; p <= productos; p++) {
                sumaProd = 0;
                maxProd = -1;
                minProd = 999999;
                rechazosProd = 0;
                agoProd = bajProd = optProd = excProd = 0;
                System.out.println("\n=== Producto #" + p + " (20 registros de stock: 0 a 1000 uds) ===");
                for (r = 1; r <= REGISTROS_POR_PRODUCTO; r++) {
                    System.out.print("  Producto #" + p + " - Reg " + r + " -> Stock (0-1000): ");
                    stock = Integer.parseInt(sc.nextLine().trim());
                    while (stock < 0 || stock > 1000) {
                        System.out.print("  [Invalido] Debe estar entre 0 y 1000 unidades. Reingrese: ");
                        rechazosProd++;
                        totalRechazos++;
                        stock = Integer.parseInt(sc.nextLine().trim());
                    }
                    sumaProd += stock;
                    sumaGeneral += stock;
                    totalValidos++;
                    if (stock > maxProd) maxProd = stock;
                    if (stock < minProd) minProd = stock;
                    if (stock > maxGeneral) maxGeneral = stock;
                    if (stock < minGeneral) minGeneral = stock;
                    if (stock == 0) {
                        agoProd++;
                        totalAgo++;
                        if (p % 2 != 0) {
                            System.out.println("    [Alerta] Quiebre de stock (0 uds) en producto #" + p);
                        }
                    } else if (stock < 200) {
                        bajProd++;
                        totalBaj++;
                    } else if (stock <= 700) {
                        optProd++;
                        totalOpt++;
                        if (p % 2 == 0 && stock >= 500) {
                            System.out.println("    [Destacado] Stock optimo alto (>= 500) en producto #" + p);
                        }
                    } else {
                        excProd++;
                        totalExc++;
                        if (stock >= 900) {
                            System.out.println("    [Aviso] Sobrestock elevado (>= 900 uds) en registro " + r);
                        }
                    }
                }

                promProd = (double) sumaProd / REGISTROS_POR_PRODUCTO;
                System.out.println("\n-- Informe Parcial - Producto #" + p + " --");
                System.out.printf("Total unidades: %d | Promedio: %.2f | Mayor: %d | Menor: %d | Rechazos: %d%n",
                        sumaProd, promProd, maxProd, minProd, rechazosProd);
                System.out.printf("Agotado(0): %d | Bajo(1-199): %d | Optimo(200-700): %d | Exceso(701-1000): %d%n",
                        agoProd, bajProd, optProd, excProd);
            }

            promGeneral = (totalValidos > 0) ? ((double) sumaGeneral / totalValidos) : 0;
            double base = (totalValidos > 0) ? totalValidos : 1.0;
            if (promGeneral >= 700) {
                if (totalExc > totalOpt) {
                    clasificacionFinal = "INVENTARIO CON TENDENCIA A SOBRESTOCK";
                } else {
                    clasificacionFinal = "INVENTARIO CON ALTA DISPONIBILIDAD";
                }
            } else if (promGeneral >= 200) {
                clasificacionFinal = "NIVEL DE INVENTARIO EQUILIBRADO";
            } else {
                if (totalAgo > 0) {
                    clasificacionFinal = "INVENTARIO BAJO CON QUIEBRES DE STOCK";
                } else {
                    clasificacionFinal = "INVENTARIO BAJO - REVISAR REPOSICION";
                }
            }
            System.out.println("\n================ INFORME GENERAL DE INVENTARIO ================");
            System.out.println("Total procesado (unidades acumuladas): " + sumaGeneral);
            System.out.println("Registros validos: " + totalValidos);
            System.out.println("Registros rechazados: " + totalRechazos);
            System.out.printf("Promedio general: %.2f%n", promGeneral);
            System.out.println("Mayor valor: " + maxGeneral);
            System.out.println("Menor valor: " + minGeneral);
            System.out.printf("Agotado: %d (%.1f%%)%n", totalAgo, (totalAgo * 100.0) / base);
            System.out.printf("Bajo:    %d (%.1f%%)%n", totalBaj, (totalBaj * 100.0) / base);
            System.out.printf("Optimo:  %d (%.1f%%)%n", totalOpt, (totalOpt * 100.0) / base);
            System.out.printf("Exceso:  %d (%.1f%%)%n", totalExc, (totalExc * 100.0) / base);
            System.out.println("Clasificacion final: " + clasificacionFinal);
            System.out.print("\nIngrese 1 para procesar otro lote o 99 para finalizar: ");
            opcionSalida = Integer.parseInt(sc.nextLine().trim());
            while (opcionSalida != 1 && opcionSalida != 99) {
                System.out.print("Codigo invalido. Ingrese 1 (repetir) o 99 (salir): ");
                opcionSalida = Integer.parseInt(sc.nextLine().trim());
            }
        } while (opcionSalida == 1);
        System.out.println("\nSistema de administracion de inventario cerrado correctamente. Hasta pronto.");
        sc.close();
    }
}


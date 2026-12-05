import java.util.Scanner;

public class Eje9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int REGISTROS_POR_GRUPO = 20;

        int op, grupos, g, r, rechazosGrupo;
        double venta, sumaGrupo, promGrupo, maxGrupo, minGrupo;
        int bajaGrupo, metaGrupo, altaGrupo, topGrupo, espGrupo;

        boolean hayDatos = false;
        boolean mostrarInforme;
        int ultGrupos = 0, ultValidos = 0, ultRechazos = 0;
        double ultSuma = 0, ultProm = 0, ultMax = 0, ultMin = 999999;
        int ultBaj = 0, ultMet = 0, ultAlt = 0, ultTop = 0, ultEsp = 0;
        int mejorGrupo = 0, peorGrupo = 0;
        double mejorProm = -1, peorProm = 999999;

        do {
            mostrarInforme = false;
            System.out.println("1. Procesar grupos de ventas ");
            System.out.println("2. Consultar ultimo informe general");
            System.out.println("3. Salir del sistema");
            System.out.print("Seleccione una opcion: ");
            op = sc.nextInt();

            while (op < 1 || op > 3) {
                System.out.print("Opcion invalida. Ingrese 1, 2 o 3: ");
                op = sc.nextInt();
            }

            if (op == 1) {
                System.out.print("Cantidad de grupos a evaluar  ");
                grupos = sc.nextInt();
                while (grupos < 1) {
                    System.out.print("Ingrese al menos 1 grupo: ");
                    grupos = sc.nextInt();
                }
                ultGrupos = grupos;
                ultValidos = 0;
                ultRechazos = 0;
                ultSuma = 0;
                ultMax = 0;
                ultMin = 999999;
                ultBaj = ultMet = ultAlt = ultTop = ultEsp = 0;
                mejorProm = -1;
                peorProm = 999999;
                mejorGrupo = peorGrupo = 0;
                for (g = 1; g <= grupos; g++) {
                    sumaGrupo = 0;
                    maxGrupo = 0;
                    minGrupo = 999999;
                    rechazosGrupo = 0;
                    bajaGrupo = metaGrupo = altaGrupo = topGrupo = espGrupo = 0;
                    for (r = 1; r <= REGISTROS_POR_GRUPO; r++) {
                        System.out.print("Grupo " + g + " | Vendedor " + r + " | Venta USD (100-5000): ");
                        venta = sc.nextDouble();
                        while (venta < 100 || venta > 5000) {
                            System.out.print("  [RECHAZO] Fuera de rango (100-5000). Reingrese venta: ");
                            rechazosGrupo++;
                            ultRechazos++;
                            venta = sc.nextDouble();
                        }
                        sumaGrupo += venta;
                        ultSuma += venta;
                        ultValidos++;
                        if (venta > maxGrupo) maxGrupo = venta;
                        if (venta < minGrupo) minGrupo = venta;
                        if (venta > ultMax) ultMax = venta;
                        if (venta < ultMin) ultMin = venta;
                        if (venta < 1000) {
                            bajaGrupo++;
                            ultBaj++;
                            if (g % 2 == 0 && venta < 250) {
                                espGrupo++;
                                ultEsp++;
                            }
                        } else if (venta < 2500) {
                            metaGrupo++;
                            ultMet++;
                        } else if (venta < 4000) {
                            altaGrupo++;
                            ultAlt++;
                            if (g % 2 != 0 && venta >= 3500) {
                                espGrupo++;
                                ultEsp++;
                            }
                        } else {
                            topGrupo++;
                            ultTop++;
                            if (g % 2 == 0 && venta == 5000) {
                                espGrupo++;
                                ultEsp++;
                            }
                        }
                    }
                    promGrupo = sumaGrupo / REGISTROS_POR_GRUPO;
                    if (promGrupo > mejorProm) {
                        mejorProm = promGrupo;
                        mejorGrupo = g;
                    }
                    if (promGrupo < peorProm) {
                        peorProm = promGrupo;
                        peorGrupo = g;
                    }
                    System.out.println("\n--- Informe Parcial - Grupo " + g + " ---");
                    System.out.printf("Total: $%.2f | Promedio: $%.2f | Max: $%.2f | Min: $%.2f | Rechazos: %d%n",
                            sumaGrupo, promGrupo, maxGrupo, minGrupo, rechazosGrupo);
                    System.out.printf("Baja(100-999):%d Meta(1000-2499):%d Alta(2500-3999):%d Top(4000-5000):%d Esp:%d%n",
                            bajaGrupo, metaGrupo, altaGrupo, topGrupo, espGrupo);
                }

                ultProm = (ultValidos > 0) ? (ultSuma / ultValidos) : 0;
                hayDatos = true;
                mostrarInforme = true;

            } else if (op == 2) {
                if (hayDatos) {
                    mostrarInforme = true;
                } else {
                    System.out.println("Aviso: aun no hay un informe registrado para consultar.");
                }
            }
            if (mostrarInforme) {
                double divisor = (ultValidos > 0) ? ultValidos : 1.0;
                System.out.println("\n================ INFORME GENERAL ================");
                System.out.printf("Grupos: %d | Registros validos: %d | Rechazos: %d%n",
                        ultGrupos, ultValidos, ultRechazos);
                System.out.printf("Total vendido: $%.2f | Promedio general: $%.2f%n", ultSuma, ultProm);
                System.out.printf("Venta maxima: $%.2f | Venta minima: $%.2f%n", ultMax, ultMin);
                System.out.printf("Baja:     %d (%.1f%%)%n", ultBaj, (ultBaj * 100.0) / divisor);
                System.out.printf("Meta:     %d (%.1f%%)%n", ultMet, (ultMet * 100.0) / divisor);
                System.out.printf("Alta:     %d (%.1f%%)%n", ultAlt, (ultAlt * 100.0) / divisor);
                System.out.printf("Top:      %d (%.1f%%)%n", ultTop, (ultTop * 100.0) / divisor);
                System.out.printf("Especial: %d (%.1f%%)%n", ultEsp, (ultEsp * 100.0) / divisor);
                System.out.printf("Mayor promedio: Grupo %d ($%.2f) | Menor promedio: Grupo %d ($%.2f)%n",
                        mejorGrupo, mejorProm, peorGrupo, peorProm);
    
            }

        } while (op != 3);
        System.out.println("Sistema de control de ventas cerrado correctamente.");
        sc.close();
    }
}
    


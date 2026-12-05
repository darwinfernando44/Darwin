 import java.util.Scanner;

public class Eje5{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double TASA_IMP = 0.15;
        int op, grupos, g, r, rechazosGrupo;
        double importe, impRegistro, totalRegistro;
        double sumaGrupo, impGrupo, totGrupo, promGrupo, maxGrupo, minGrupo;
        int bajaGrupo, mediaGrupo, altaGrupo, espGrupo;
        boolean hayDatos = false;
        int ultGrupos = 0, ultValidos = 0, ultRechazos = 0;
        double ultSuma = 0, ultImp = 0, ultTotal = 0, ultProm = 0;
        double ultMax = -1, ultMin = 9999999;
        int ultBaj = 0, ultMed = 0, ultAlt = 0, ultEsp = 0;
        int mejorGrupo = 0, peorGrupo = 0;
        double mejorProm = -1, peorProm = 9999999;

        do {
            System.out.println("\n1. Registrar facturacion ");
            System.out.println("2. Consultar ultimo informe");
            System.out.println("3. Salir");
            System.out.print("Opcion: ");
            op = sc.nextInt();
            while (op < 1 || op > 3) {
                System.out.print("Invalida : ");
                op = sc.nextInt();
            }

            if (op == 1) {
                System.out.print("Cantidad de grupos : ");
                grupos = sc.nextInt();
                while (grupos < 1) {
                    System.out.print("Ingrese al menos 1: ");
                    grupos = sc.nextInt();
                }
                ultGrupos = grupos;
                ultValidos = 0;
                ultRechazos = 0;
                ultSuma = ultImp = ultTotal = 0;
                ultMax = -1;
                ultMin = 9999999;
                ultBaj = ultMed = ultAlt = ultEsp = 0;
                mejorProm = -1;
                peorProm = 9999999;

                for (g = 1; g <= grupos; g++) {
                    sumaGrupo = impGrupo = totGrupo = 0;
                    maxGrupo = -1;
                    minGrupo = 9999999;
                    rechazosGrupo = 0;
                    bajaGrupo = mediaGrupo = altaGrupo = espGrupo = 0;

                    for (r = 1; r <= 15; r++) {
                        System.out.print("Grupo " + g + " - Factura " + r + " - Importe USD (1-10000): ");
                        importe = sc.nextDouble();

                        while (importe < 1 || importe > 10000) {
                            System.out.print("Fuera de rango (1-10000). Reingrese: ");
                            rechazosGrupo++;
                            ultRechazos++;
                            importe = sc.nextDouble();
                        }

                        impRegistro = importe * TASA_IMP;
                        totalRegistro = importe + impRegistro;

                        sumaGrupo += importe;
                        impGrupo += impRegistro;
                        totGrupo += totalRegistro;

                        ultSuma += importe;
                        ultImp += impRegistro;
                        ultTotal += totalRegistro;
                        ultValidos++;

                        if (importe > maxGrupo) maxGrupo = importe;
                        if (importe < minGrupo) minGrupo = importe;
                        if (importe > ultMax) ultMax = importe;
                        if (importe < ultMin) ultMin = importe;
                        if (importe < 500) {
                            bajaGrupo++;
                            ultBaj++;
                        } else {
                            if (importe <= 2500) {
                                mediaGrupo++;
                                ultMed++;
                                if (g % 2 == 0 && importe >= 1500) {
                                    espGrupo++;
                                    ultEsp++;
                                }
                            } else {
                                altaGrupo++;
                                ultAlt++;
                                if (g % 2 != 0 && importe >= 5000) {
                                    espGrupo++;
                                    ultEsp++;
                                }
                            }
                        }
                    }

                    promGrupo = sumaGrupo / 15.0;
                    if (promGrupo > mejorProm) {
                        mejorProm = promGrupo;
                        mejorGrupo = g;
                    }
                    if (promGrupo < peorProm) {
                        peorProm = promGrupo;
                        peorGrupo = g;
                    }
                    System.out.println("\n--- Informe Parcial Grupo " + g + " ---");
                    System.out.printf("Subtotal: $%.2f | Imp(15%%): $%.2f | Total: $%.2f | Prom: $%.2f%n",
                            sumaGrupo, impGrupo, totGrupo, promGrupo);
                    System.out.printf("Max: $%.2f | Min: $%.2f | Rechazos: %d%n",
                            maxGrupo, minGrupo, rechazosGrupo);
                    System.out.printf("Baja(<500):%d Media(500-2500):%d Alta(>2500):%d Esp:%d%n",
                            bajaGrupo, mediaGrupo, altaGrupo, espGrupo);
                }

                ultProm = (ultValidos > 0) ? (ultSuma / ultValidos) : 0;
                hayDatos = true;
                System.out.println("\n=== INFORME GENERAL ===");
                System.out.printf("Grupos: %d | Validos: %d | Rechazos: %d%n", ultGrupos, ultValidos, ultRechazos);
                System.out.printf("Subtotal: $%.2f | Impuesto: $%.2f | Total: $%.2f | Prom: $%.2f%n",
                        ultSuma, ultImp, ultTotal, ultProm);
                System.out.printf("Max: $%.2f | Min: $%.2f%n", ultMax, ultMin);
                System.out.printf("Baja: %d (%.1f%%) | Media: %d (%.1f%%) | Alta: %d (%.1f%%)%n",
                        ultBaj, (ultBaj * 100.0) / ultValidos,
                        ultMed, (ultMed * 100.0) / ultValidos,
                        ultAlt, (ultAlt * 100.0) / ultValidos);
                System.out.printf("Especiales: %d (%.1f%%)%n", ultEsp, (ultEsp * 100.0) / ultValidos);
                System.out.printf("Mayor prom: Grupo %d ($%.2f) | Menor prom: Grupo %d ($%.2f)%n",
                        mejorGrupo, mejorProm, peorGrupo, peorProm);

            } else if (op == 2) {
                if (hayDatos) {
                    System.out.println("\n=== CONSULTA ULTIMO INFORME ===");
                    System.out.printf("Subtotal: $%.2f | Impuesto: $%.2f | Total: $%.2f | Prom: $%.2f%n",
                            ultSuma, ultImp, ultTotal, ultProm);
                    System.out.printf("Max: $%.2f | Min: $%.2f | Rechazos: %d%n",
                            ultMax, ultMin, ultRechazos);
                    System.out.printf("Baja: %d (%.1f%%) | Media: %d (%.1f%%) | Alta: %d (%.1f%%) | Esp: %d%n",
                            ultBaj, (ultBaj * 100.0) / ultValidos,
                            ultMed, (ultMed * 100.0) / ultValidos,
                            ultAlt, (ultAlt * 100.0) / ultValidos, ultEsp);
                    System.out.printf("Mayor prom: Grupo %d ($%.2f) | Menor prom: Grupo %d ($%.2f)%n",
                            mejorGrupo, mejorProm, peorGrupo, peorProm);
                } else {
                    System.out.println("Aun no hay datos registrados.");
                }
            }
        } while (op != 3);
    
        System.out.println("A salido del programa");

        sc.close();
    }
    
}

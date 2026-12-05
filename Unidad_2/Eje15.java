import java.util.Scanner;

public class Eje15 {
  public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int REGISTROS_POR_FACTURA = 15;
        final double TASA_IVA = 0.15;
        int facturas, f, r, rechazosFac;
        double importe, ivaReg, totalReg;
        double sumaFac, ivaFac, totalFac, promFac, maxFac, minFac;
        int bajFac, medFac, altFac, topFac;
        int totalValidos, totalRechazos;
        double sumaGeneral, ivaGeneral, totalGeneral, promGeneral, maxGeneral, minGeneral;
        int totalBaj, totalMed, totalAlt, totalTop;
        String clasificacionFinal;
        char decision;
        do {
            System.out.print("Ingrese la cantidad de facturas a procesar (>= 1): ");
            facturas = Integer.parseInt(sc.next().trim());
            while (facturas < 1) {
                System.out.print("Cantidad invalida. Ingrese al menos 1 factura: ");
                facturas = Integer.parseInt(sc.next().trim());
            }
            totalValidos = 0;
            totalRechazos = 0;
            sumaGeneral = 0;
            ivaGeneral = 0;
            totalGeneral = 0;
            maxGeneral = 0;
            minGeneral = 9999999;
            totalBaj = totalMed = totalAlt = totalTop = 0;
            for (f = 1; f <= facturas; f++) {
                sumaFac = 0;
                ivaFac = 0;
                totalFac = 0;
                maxFac = 0;
                minFac = 9999999;
                rechazosFac = 0;
                bajFac = medFac = altFac = topFac = 0;
                System.out.println("\n--- Factura " + f + " (15 registros de importe: $1 a $10000) ---");
                for (r = 1; r <= REGISTROS_POR_FACTURA; r++) {
                    System.out.print("Factura " + f + " | Reg " + r + " | Importe USD (1-10000): ");
                    importe = Double.parseDouble(sc.next().replace(",", ".").trim());
                    while (importe < 1 || importe > 10000) {
                        System.out.print("  [Rechazado] Importe fuera de 1-10000. Reingrese: ");
                        rechazosFac++;
                        totalRechazos++;
                        importe = Double.parseDouble(sc.next().replace(",", ".").trim());
                    }
                    ivaReg = importe * TASA_IVA;
                    totalReg = importe + ivaReg;
                    sumaFac += importe;
                    ivaFac += ivaReg;
                    totalFac += totalReg;
                    sumaGeneral += importe;
                    ivaGeneral += ivaReg;
                    totalGeneral += totalReg;
                    totalValidos++;
                    if (importe > maxFac) maxFac = importe;
                    if (importe < minFac) minFac = importe;
                    if (importe > maxGeneral) maxGeneral = importe;
                    if (importe < minGeneral) minGeneral = importe;
                    if (importe < 500) {
                        bajFac++;
                        totalBaj++;
                        if (importe < 50) {
                            System.out.println("  [Aviso] Importe menor a $50 en registro " + r);
                        }
                    } else if (importe <= 2500) {
                        medFac++;
                        totalMed++;
                    } else if (importe < 7000) {
                        altFac++;
                        totalAlt++;
                        if (f % 2 == 0 && importe >= 5000) {
                            System.out.println("  [Destacado] Importe alto (>= $5000) en factura par " + f);
                        }
                    } else {
                        topFac++;
                        totalTop++;
                        if (importe == 10000) {
                            System.out.println("  [Alerta] Tope maximo de $10000 alcanzado en registro " + r);
                        }
                    }
                }

                promFac = sumaFac / REGISTROS_POR_FACTURA;
                System.out.println("\n>> Resumen Parcial - Factura " + f + " <<");
                System.out.printf("Subtotal: $%.2f | IVA(15%%): $%.2f | Total: $%.2f | Promedio: $%.2f%n",
                        sumaFac, ivaFac, totalFac, promFac);
                System.out.printf("Mayor: $%.2f | Menor: $%.2f | Rechazos: %d%n",
                        maxFac, minFac, rechazosFac);
                System.out.printf("Baja(<500): %d | Media(500-2500): %d | Alta(2501-6999): %d | Top(7000-10000): %d%n",
                        bajFac, medFac, altFac, topFac);
            }

            promGeneral = (totalValidos > 0) ? (sumaGeneral / totalValidos) : 0;
            double base = (totalValidos > 0) ? totalValidos : 1.0;
            if (promGeneral >= 5000) {
                clasificacionFinal = "FACTURACION DE ALTA CUANTIA";
            } else if (promGeneral >= 1500) {
                if (totalTop > 0) {
                    clasificacionFinal = "FACTURACION INTERMEDIA CON OPERACIONES TOP";
                } else {
                    clasificacionFinal = "FACTURACION INTERMEDIA ESTABLE";
                }
            } else {
                if (maxGeneral >= 7000) {
                    clasificacionFinal = "FACTURACION BAJA PROMEDIO CON PICOS ELEVADOS";
                } else {
                    clasificacionFinal = "FACTURACION DE BAJO IMPORTE";
                }
            }

            // Informe general final
            System.out.println("\n================ INFORME GENERAL DE FACTURACION ================");
            System.out.printf("Total procesado (subtotal): $%.2f | IVA (15%%): $%.2f | Total c/IVA: $%.2f%n",
                    sumaGeneral, ivaGeneral, totalGeneral);
            System.out.println("Registros validos: " + totalValidos);
            System.out.println("Registros rechazados: " + totalRechazos);
            System.out.printf("Promedio general (importe): $%.2f%n", promGeneral);
            System.out.printf("Mayor valor: $%.2f%n", maxGeneral);
            System.out.printf("Menor valor: $%.2f%n", minGeneral);
            System.out.printf("Baja:  %d (%.1f%%)%n", totalBaj, (totalBaj * 100.0) / base);
            System.out.printf("Media: %d (%.1f%%)%n", totalMed, (totalMed * 100.0) / base);
            System.out.printf("Alta:  %d (%.1f%%)%n", totalAlt, (totalAlt * 100.0) / base);
            System.out.printf("Top:   %d (%.1f%%)%n", totalTop, (totalTop * 100.0) / base);
            System.out.println("Clasificacion final: " + clasificacionFinal);
            System.out.print("\nIngrese 'c' para procesar otro lote o 's' para salir: ");
            decision = sc.next().toLowerCase().charAt(0);
            while (decision != 'c' && decision != 's') {
                System.out.print("Opcion invalida. Ingrese 'c' (continuar) o 's' (salir): ");
                decision = sc.next().toLowerCase().charAt(0);
            }
        } while (decision == 'c');

        System.out.println("\nSistema de facturacion cerrado correctamente. Hasta pronto.");
        sc.close();
    }
}
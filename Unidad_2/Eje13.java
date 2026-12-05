 import java.util.Scanner;

public class Eje13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int REGISTROS_POR_HUESPED = 15;
        int huespedes, h, r, noches, rechazosHuesped;
        int sumaHuesped, maxHuesped, minHuesped;
        double promHuesped;
        int cortHues, medHues, larHues, extHues;
        int totalValidos, totalRechazos, sumaGeneral;
        int maxGeneral, minGeneral;
        int totalCort, totalMed, totalLar, totalExt;
        double promGeneral;
        String clasificacionFinal;
        int continuar;
        do {
            System.out.print("Cantidad de huespedes a registrar (minimo 1): ");
            huespedes = Integer.parseInt(sc.nextLine().trim());
            while (huespedes < 1) {
                System.out.print("Valor invalido. Indique 1 o mas huespedes: ");
                huespedes = Integer.parseInt(sc.nextLine().trim());
            }
            totalValidos = 0;
            totalRechazos = 0;
            sumaGeneral = 0;
            maxGeneral = 0;
            minGeneral = 999;
            totalCort = totalMed = totalLar = totalExt = 0;
            for (h = 1; h <= huespedes; h++) {
                sumaHuesped = 0;
                maxHuesped = 0;
                minHuesped = 999;
                rechazosHuesped = 0;
                cortHues = medHues = larHues = extHues = 0;
                System.out.println("\n[Huesped #" + h + "] Ingrese 15 reservas (1 a 30 noches):");
                for (r = 1; r <= REGISTROS_POR_HUESPED; r++) {
                    System.out.print("  Huesped #" + h + " - Reserva " + r + " -> Noches (1-30): ");
                    noches = Integer.parseInt(sc.nextLine().trim());
                    while (noches < 1 || noches > 30) {
                        System.out.print("  [Error] Solo se aceptan de 1 a 30 noches. Ingrese de nuevo: ");
                        rechazosHuesped++;
                        totalRechazos++;
                        noches = Integer.parseInt(sc.nextLine().trim());
                    }
                    sumaHuesped += noches;
                    sumaGeneral += noches;
                    totalValidos++;
                    if (noches > maxHuesped) maxHuesped = noches;
                    if (noches < minHuesped) minHuesped = noches;
                    if (noches > maxGeneral) maxGeneral = noches;
                    if (noches < minGeneral) minGeneral = noches;
                    if (noches <= 3) {
                        cortHues++;
                        totalCort++;
                        if (noches == 1) {
                            System.out.println("    -> Reserva express de 1 noche en registro " + r);
                        }
                    } else if (noches <= 7) {
                        medHues++;
                        totalMed++;
                    } else if (noches <= 15) {
                        larHues++;
                        totalLar++;
                        if (h % 2 == 0 && noches >= 12) {
                            System.out.println("    -> Estancia larga destacada (huesped par, >= 12 noches)");
                        }
                    } else {
                        extHues++;
                        totalExt++;
                        if (noches >= 25) {
                            System.out.println("    -> Estadia prolongada (>= 25 noches) en registro " + r);
                        }
                    }
                }
                promHuesped = (double) sumaHuesped / REGISTROS_POR_HUESPED;
                System.out.println("\n*** Informe Parcial - Huesped #" + h + " ***");
                System.out.printf("Total noches: %d | Promedio: %.2f | Mayor: %d | Menor: %d | Rechazos: %d%n",
                        sumaHuesped, promHuesped, maxHuesped, minHuesped, rechazosHuesped);
                System.out.printf("Corta(1-3): %d | Media(4-7): %d | Larga(8-15): %d | Extendida(16-30): %d%n",
                        cortHues, medHues, larHues, extHues);
            }
            promGeneral = (totalValidos > 0) ? ((double) sumaGeneral / totalValidos) : 0;
            double base = (totalValidos > 0) ? totalValidos : 1.0;
            if (promGeneral >= 16) {
                clasificacionFinal = "OCUPACION DE LARGA ESTADIA";
            } else if (promGeneral >= 7) {
                if (totalExt > 0) {
                    clasificacionFinal = "OCUPACION INTERMEDIA CON ESTADIAS EXTENDIDAS";
                } else {
                    clasificacionFinal = "OCUPACION INTERMEDIA ESTABLE";
                }
            } else {
                if (maxGeneral >= 16) {
                    clasificacionFinal = "ROTACION CORTA CON PICOS EXTENDIDOS";
                } else {
                    clasificacionFinal = "ROTACION DE CORTA ESTADIA";
                }
            }
            System.out.println("\n================ INFORME GENERAL  ================");
            System.out.println("Total procesado (noches acumuladas): " + sumaGeneral);
            System.out.println("Registros validos: " + totalValidos);
            System.out.println("Registros rechazados: " + totalRechazos);
            System.out.printf("Promedio general: %.2f%n", promGeneral);
            System.out.println("Mayor valor: " + maxGeneral);
            System.out.println("Menor valor: " + minGeneral);
            System.out.printf("Corta:     %d (%.1f%%)%n", totalCort, (totalCort * 100.0) / base);
            System.out.printf("Media:     %d (%.1f%%)%n", totalMed, (totalMed * 100.0) / base);
            System.out.printf("Larga:     %d (%.1f%%)%n", totalLar, (totalLar * 100.0) / base);
            System.out.printf("Extendida: %d (%.1f%%)%n", totalExt, (totalExt * 100.0) / base);
            System.out.println("Clasificacion final: " + clasificacionFinal);

            System.out.print("\nDigite 1 para procesar otro lote o 0 para finalizar el programa: ");
            continuar = Integer.parseInt(sc.nextLine().trim());
            while (continuar != 0 && continuar != 1) {
                System.out.print("Entrada invalida. Digite 1 (repetir) o 0 (salir): ");
                continuar = Integer.parseInt(sc.nextLine().trim());
            }
        } while (continuar == 1);
        System.out.println("\n El sistema de reservaciones hoteleras ha terminado.");
        sc.close();
    }
}
    


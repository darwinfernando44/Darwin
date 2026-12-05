
import java.util.Scanner;
public class Eje17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int REGISTROS_POR_REPARTIDOR = 15;

        int repartidores, d, r, paquetes, rechazosRep;
        int sumaRep, maxRep, minRep;
        double promRep;
        int bajRep, regRep, altRep, picRep;
        int totalValidos, totalRechazos, sumaGeneral;
        int maxGeneral, minGeneral;
        int totalBaj, totalReg, totalAlt, totalPic;
        double promGeneral;
        String clasificacionFinal;
        int codigoSalida;

        do {
            System.out.print("Ingrese la cantidad de repartidores a procesar (>= 1): ");
            repartidores = Integer.parseInt(sc.next().trim());
            while (repartidores < 1) {
                System.out.print("Cantidad invalida. Ingrese 1 o mas repartidores: ");
                repartidores = Integer.parseInt(sc.next().trim());
            }
            totalValidos = 0;
            totalRechazos = 0;
            sumaGeneral = 0;
            maxGeneral = -1;
            minGeneral = 999999;
            totalBaj = totalReg = totalAlt = totalPic = 0;
            for (d = 1; d <= repartidores; d++) {
                sumaRep = 0;
                maxRep = -1;
                minRep = 999999;
                rechazosRep = 0;
                bajRep = regRep = altRep = picRep = 0;

                System.out.println("\n=== Repartidor " + d + " (15 registros de paquetes: 0 a 500) ===");
                for (r = 1; r <= REGISTROS_POR_REPARTIDOR; r++) {
                    System.out.print("  Repartidor " + d + " | Reg " + r + " | Paquetes (0-500): ");
                    paquetes = Integer.parseInt(sc.next().trim());
                    while (paquetes < 0 || paquetes > 500) {
                        System.out.print("  [Invalido] Rango permitido: 0 a 500 paquetes. Reingrese: ");
                        rechazosRep++;
                        totalRechazos++;
                        paquetes = Integer.parseInt(sc.next().trim());
                    }

                    sumaRep += paquetes;
                    sumaGeneral += paquetes;
                    totalValidos++;
                    if (paquetes > maxRep) maxRep = paquetes;
                    if (paquetes < minRep) minRep = paquetes;
                    if (paquetes > maxGeneral) maxGeneral = paquetes;
                    if (paquetes < minGeneral) minGeneral = paquetes;
                    if (paquetes < 100) {
                        bajRep++;
                        totalBaj++;
                        if (paquetes == 0) {
                            System.out.println("    [Aviso] 0 paquetes entregados en el registro " + r);
                        }
                    } else if (paquetes <= 249) {
                        regRep++;
                        totalReg++;
                    } else if (paquetes <= 399) {
                        altRep++;
                        totalAlt++;
                        if (d % 2 == 0 && paquetes >= 350) {
                            System.out.println("    [Destacado] Alta carga (>= 350) en repartidor par " + d);
                        }
                    } else {
                        picRep++;
                        totalPic++;
                        if (paquetes >= 480) {
                            System.out.println("    [Alerta] Pico extremo (>= 480 paquetes) en registro " + r);
                        }
                    }
                }

                promRep = (double) sumaRep / REGISTROS_POR_REPARTIDOR;
                System.out.println("\n-- Informe Parcial - Repartidor " + d + " --");
                System.out.printf("Total paquetes: %d | Promedio: %.2f | Mayor: %d | Menor: %d | Rechazos: %d%n",
                        sumaRep, promRep, maxRep, minRep, rechazosRep);
                System.out.printf("Baja(<100): %d | Regular(100-249): %d | Alta(250-399): %d | Pico(400-500): %d%n",
                        bajRep, regRep, altRep, picRep);
            }

            promGeneral = (totalValidos > 0) ? ((double) sumaGeneral / totalValidos) : 0;
            double base = (totalValidos > 0) ? totalValidos : 1.0;
            if (promGeneral >= 350) {
                clasificacionFinal = "CUMPLIMIENTO LOGISTICO DE ALTA CAPACIDAD";
            } else if (promGeneral >= 150) {
                if (totalPic > 0) {
                    clasificacionFinal = "CUMPLIMIENTO MODERADO CON PICOS DE ENTREGA";
                } else {
                    clasificacionFinal = "CUMPLIMIENTO LOGISTICO ESTABLE";
                }
            } else {
                if (maxGeneral >= 400) {
                    clasificacionFinal = "CUMPLIMIENTO BAJO PROMEDIO CON JORNADA PICO";
                } else {
                    clasificacionFinal = "CUMPLIMIENTO LOGISTICO DEFICIENTE";
                }
            }
            System.out.println("\n================ INFORME GENERAL DE DISTRIBUCION ================");
            System.out.println("Total procesado (paquetes acumulados): " + sumaGeneral);
            System.out.println("Registros validos: " + totalValidos);
            System.out.println("Registros rechazados: " + totalRechazos);
            System.out.printf("Promedio general: %.2f%n", promGeneral);
            System.out.println("Mayor valor: " + maxGeneral);
            System.out.println("Menor valor: " + minGeneral);
            System.out.printf("Baja:    %d (%.1f%%)%n", totalBaj, (totalBaj * 100.0) / base);
            System.out.printf("Regular: %d (%.1f%%)%n", totalReg, (totalReg * 100.0) / base);
            System.out.printf("Alta:    %d (%.1f%%)%n", totalAlt, (totalAlt * 100.0) / base);
            System.out.printf("Pico:    %d (%.1f%%)%n", totalPic, (totalPic * 100.0) / base);
            System.out.println("Clasificacion final: " + clasificacionFinal);
            System.out.print("\nIngrese 2 para repetir el proceso o 9 para finalizar: ");
            codigoSalida = Integer.parseInt(sc.next().trim());
            while (codigoSalida != 2 && codigoSalida != 9) {
                System.out.print("Codigo no valido. Ingrese 2 (repetir) o 9 (salir): ");
                codigoSalida = Integer.parseInt(sc.next().trim());
            }

        } while (codigoSalida == 2);

        System.out.println("\nSistema de distribucion logistica finalizado correctamente. Hasta pronto.");
        sc.close();
    }
}    


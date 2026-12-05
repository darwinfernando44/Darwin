
import java.util.Scanner;
public class Eje14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int REGISTROS_POR_TRABAJADOR = 15;
        int trabajadores, t, r, rechazosTrab;
        double horas, sumaTrab, promTrab, maxTrab, minTrab;
        int bajTrab, regTrab, pleTrab, extTrab;
        int totalValidos, totalRechazos;
        double sumaGeneral, maxGeneral, minGeneral, promGeneral;
        int totalBaj, totalReg, totalPle, totalExt;
        String clasificacionFinal;
        String accionFinal;
        do {
            System.out.print("Cuantos trabajadores desea procesar? (>= 1): ");
            trabajadores = Integer.parseInt(sc.nextLine().trim());
            while (trabajadores < 1) {
                System.out.print("Cantidad invalida. Escriba un numero mayor o igual a 1: ");
                trabajadores = Integer.parseInt(sc.nextLine().trim());
            }

            totalValidos = 0;
            totalRechazos = 0;
            sumaGeneral = 0;
            maxGeneral = -1;
            minGeneral = 999999;
            totalBaj = totalReg = totalPle = totalExt = 0;
            for (t = 1; t <= trabajadores; t++) {
                sumaTrab = 0;
                maxTrab = -1;
                minTrab = 999999;
                rechazosTrab = 0;
                bajTrab = regTrab = pleTrab = extTrab = 0;

                System.out.println("\n=== Trabajador " + t + " (15 registros de horas: 0 a 240) ===");
                for (r = 1; r <= REGISTROS_POR_TRABAJADOR; r++) {
                    System.out.print("  Trabajador " + t + " | Reg " + r + " | Horas (0-240): ");
                    horas = Double.parseDouble(sc.nextLine().replace(",", ".").trim());
                    while (horas < 0 || horas > 240) {
                        System.out.print("  [Invalido] Rango permitido: 0 a 240 horas. Ingrese de nuevo: ");
                        rechazosTrab++;
                        totalRechazos++;
                        horas = Double.parseDouble(sc.nextLine().replace(",", ".").trim());
                    }
                    sumaTrab += horas;
                    sumaGeneral += horas;
                    totalValidos++;
                    if (horas > maxTrab) maxTrab = horas;
                    if (horas < minTrab) minTrab = horas;
                    if (horas > maxGeneral) maxGeneral = horas;
                    if (horas < minGeneral) minGeneral = horas;
                    if (horas < 80) {
                        bajTrab++;
                        totalBaj++;
                        if (horas == 0) {
                            System.out.println("    [Aviso] Registro con 0 horas en el registro " + r);
                        }
                    } else if (horas < 160) {
                        regTrab++;
                        totalReg++;
                    } else if (horas <= 180) {
                        pleTrab++;
                        totalPle++;
                        if (t % 2 == 0) {
                            System.out.println("    [Cumplimiento] Jornada plena en trabajador par (reg " + r + ")");
                        }
                    } else {
                        extTrab++;
                        totalExt++;
                        if (horas >= 220) {
                            System.out.println("    [Alerta] Sobrecarga elevada (>= 220 h) en registro " + r);
                        }
                    }
                }

                promTrab = sumaTrab / REGISTROS_POR_TRABAJADOR;
                System.out.println("\n-- Informe Parcial - Trabajador " + t + " --");
                System.out.printf("Total horas: %.2f | Promedio: %.2f | Mayor: %.2f | Menor: %.2f | Rechazos: %d%n",
                        sumaTrab, promTrab, maxTrab, minTrab, rechazosTrab);
                System.out.printf("Baja(<80): %d | Regular(80-159): %d | Plena(160-180): %d | Extra(>180): %d%n",
                        bajTrab, regTrab, pleTrab, extTrab);
            }

            promGeneral = (totalValidos > 0) ? (sumaGeneral / totalValidos) : 0;
            double base = (totalValidos > 0) ? totalValidos : 1.0;
            if (promGeneral >= 160) {
                if (totalExt > totalPle) {
                    clasificacionFinal = "ALTA CARGA LABORAL CON EXCESO DE HORAS EXTRA";
                } else {
                    clasificacionFinal = "ASISTENCIA LABORAL OPTIMA";
                }
            } else if (promGeneral >= 80) {
                clasificacionFinal = "ASISTENCIA LABORAL MODERADA";
            } else {
                if (maxGeneral >= 160) {
                    clasificacionFinal = "ASISTENCIA BAJA GENERAL CON PICO JORNADA COMPLETA";
                } else {
                    clasificacionFinal = "ASISTENCIA LABORAL DEFICIENTE";
                }
            }
            System.out.println("\n================ INFORME GENERAL DE ASISTENCIA ================");
            System.out.printf("Total procesado (horas acumuladas): %.2f%n", sumaGeneral);
            System.out.println("Registros validos: " + totalValidos);
            System.out.println("Registros rechazados: " + totalRechazos);
            System.out.printf("Promedio general: %.2f%n", promGeneral);
            System.out.printf("Mayor valor: %.2f%n", maxGeneral);
            System.out.printf("Menor valor: %.2f%n", minGeneral);
            System.out.printf("Baja:    %d (%.1f%%)%n", totalBaj, (totalBaj * 100.0) / base);
            System.out.printf("Regular: %d (%.1f%%)%n", totalReg, (totalReg * 100.0) / base);
            System.out.printf("Plena:   %d (%.1f%%)%n", totalPle, (totalPle * 100.0) / base);
            System.out.printf("Extra:   %d (%.1f%%)%n", totalExt, (totalExt * 100.0) / base);
            System.out.println("Clasificacion final: " + clasificacionFinal);
            System.out.print("\nEscriba 'repetir' para otro lote o 'salir' para terminar: ");
            accionFinal = sc.nextLine().trim().toLowerCase();
            while (!accionFinal.equals("repetir") && !accionFinal.equals("salir")) {
                System.out.print("Comando no reconocido. Escriba 'repetir' o 'salir': ");
                accionFinal = sc.nextLine().trim().toLowerCase();
            }
        } while (accionFinal.equals("repetir"));
        System.out.println("\nEjecucion concluida. Control de asistencia cerrado de forma segura.");
        sc.close();
    }
}
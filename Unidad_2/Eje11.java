import java.util.Scanner;

public class Eje11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int REGISTROS_POR_PACIENTE = 15;
        int pacientes, p, r, prioridad, rechazosPaciente;
        int sumaPaciente, maxPaciente, minPaciente;
        double promPaciente;
        int bajaPac, modPac, altaPac, critPac;

        int totalValidos, totalRechazos, sumaGeneral;
        int maxGeneral, minGeneral;
        int totalBaja, totalMod, totalAlta, totalCrit;
        double promGeneral;
        String clasificacionFinal;
        char repetir;
        do {
            System.out.print("Ingrese la cantidad de pacientes a procesar (>= 1): ");
            pacientes = sc.nextInt();
            while (pacientes < 1) {
                System.out.print("Cantidad invalida. Ingrese al menos 1 paciente: ");
                pacientes = sc.nextInt();
            }
            totalValidos = 0;
            totalRechazos = 0;
            sumaGeneral = 0;
            maxGeneral = 0;
            minGeneral = 999;
            totalBaja = totalMod = totalAlta = totalCrit = 0;
            for (p = 1; p <= pacientes; p++) {
                sumaPaciente = 0;
                maxPaciente = 0;
                minPaciente = 999;
                rechazosPaciente = 0;
                bajaPac = modPac = altaPac = critPac = 0;

                System.out.println("\n--- Paciente " + p + " (15 registros de prioridad: 1 a 100) ---");
                for (r = 1; r <= REGISTROS_POR_PACIENTE; r++) {
                    System.out.print("Paciente " + p + " - Registro " + r + " - Prioridad (1-100): ");
                    prioridad = sc.nextInt();
                    while (prioridad < 1 || prioridad > 100) {
                        System.out.print("  Prioridad invalida (debe ser 1 a 100). Reingrese: ");
                        rechazosPaciente++;
                        totalRechazos++;
                        prioridad = sc.nextInt();
                    }

                    sumaPaciente += prioridad;
                    sumaGeneral += prioridad;
                    totalValidos++;
                    if (prioridad > maxPaciente) maxPaciente = prioridad;
                    if (prioridad < minPaciente) minPaciente = prioridad;
                    if (prioridad > maxGeneral) maxGeneral = prioridad;
                    if (prioridad < minGeneral) minGeneral = prioridad;
                    if (prioridad <= 30) {
                        bajaPac++;
                        totalBaja++;
                    } else if (prioridad <= 60) {
                        modPac++;
                        totalMod++;
                        if (prioridad >= 50) {
                            System.out.println("  [Nota] Prioridad moderada elevada en registro " + r);
                        }
                    } else if (prioridad <= 85) {
                        altaPac++;
                        totalAlta++;
                    } else {
                        critPac++;
                        totalCrit++;
                        if (prioridad >= 95) {
                            System.out.println("  [Alerta] Emergencia critica (95-100) en registro " + r);
                        }
                    }
                }

                promPaciente = (double) sumaPaciente / REGISTROS_POR_PACIENTE;

                // Informe parcial del paciente
                System.out.println("\n>> Resumen Parcial - Paciente " + p + " <<");
                System.out.printf("Total: %d | Promedio: %.2f | Mayor: %d | Menor: %d | Rechazos: %d%n",
                        sumaPaciente, promPaciente, maxPaciente, minPaciente, rechazosPaciente);
                System.out.printf("Baja(1-30): %d | Moderada(31-60): %d | Alta(61-85): %d | Critica(86-100): %d%n",
                        bajaPac, modPac, altaPac, critPac);
            }

            promGeneral = (totalValidos > 0) ? ((double) sumaGeneral / totalValidos) : 0;
            double base = (totalValidos > 0) ? totalValidos : 1.0;
            if (promGeneral >= 75) {
                clasificacionFinal = "ATENCION PRIORITARIA ALTA";
            } else if (promGeneral >= 50) {
                if (totalCrit > 0) {
                    clasificacionFinal = "ATENCION MODERADA CON CASOS CRITICOS";
                } else {
                    clasificacionFinal = "ATENCION MODERADA ESTABLE";
                }
            } else {
                if (maxGeneral >= 86) {
                    clasificacionFinal = "BAJA PRIORIDAD GENERAL (REVISAR PICO CRITICO)";
                } else {
                    clasificacionFinal = "SEGUIMIENTO RUTINARIO";
                }
            }
            System.out.println("\n================ INFORME HOSPITALARIO GENERAL ================");
            System.out.println("Total procesado (suma de prioridades): " + sumaGeneral);
            System.out.println("Registros validos: " + totalValidos);
            System.out.println("Registros rechazados: " + totalRechazos);
            System.out.printf("Promedio general: %.2f%n", promGeneral);
            System.out.println("Mayor valor: " + maxGeneral);
            System.out.println("Menor valor: " + minGeneral);
            System.out.printf("Baja:     %d (%.1f%%)%n", totalBaja, (totalBaja * 100.0) / base);
            System.out.printf("Moderada: %d (%.1f%%)%n", totalMod, (totalMod * 100.0) / base);
            System.out.printf("Alta:     %d (%.1f%%)%n", totalAlta, (totalAlta * 100.0) / base);
            System.out.printf("Critica:  %d (%.1f%%)%n", totalCrit, (totalCrit * 100.0) / base);
            System.out.println("Clasificacion final: " + clasificacionFinal);
            System.out.print("\nDesea realizar otro procesamiento? (s/n): ");
            repetir = sc.next().toLowerCase().charAt(0);
            while (repetir != 's' && repetir != 'n') {
                System.out.print("Responda con 's' o 'n': ");
                repetir = sc.next().toLowerCase().charAt(0);
            }
        } while (repetir == 's');

        System.out.println("\nSistema hospitalario finalizado correctamente. Hasta pronto.");
        sc.close();
    }
}


 import java.util.Scanner;

public class Eje16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int REGISTROS_POR_PARTICIPANTE = 15;
        int participantes, p, r, rechazosPart;
        double nivel, sumaPart, promPart, maxPart, minPart;
        int insPart, basPart, intPart, avzPart;
        int totalValidos, totalRechazos;
        double sumaGeneral, maxGeneral, minGeneral, promGeneral;
        int totalIns, totalBas, totalInt, totalAvz;
        String clasificacionFinal;
        String respuesta;

        do {
            System.out.print("Ingrese la cantidad de participantes a evaluar (>= 1): ");
            participantes = Integer.parseInt(sc.nextLine().trim());
            while (participantes < 1) {
                System.out.print("Cantidad invalida. Ingrese 1 o mas participantes: ");
                participantes = Integer.parseInt(sc.nextLine().trim());
            }
            totalValidos = 0;
            totalRechazos = 0;
            sumaGeneral = 0;
            maxGeneral = -1;
            minGeneral = 999;
            totalIns = totalBas = totalInt = totalAvz = 0;
            for (p = 1; p <= participantes; p++) {
                sumaPart = 0;
                maxPart = -1;
                minPart = 999;
                rechazosPart = 0;
                insPart = basPart = intPart = avzPart = 0;

                System.out.println("\n--- Participante " + p + " (15 evaluaciones: 0 a 100 puntos) ---");
                for (r = 1; r <= REGISTROS_POR_PARTICIPANTE; r++) {
                    System.out.print("Participante " + p + " | Evaluacion " + r + " | Nivel (0-100): ");
                    nivel = Double.parseDouble(sc.nextLine().replace(",", ".").trim());
                    while (nivel < 0 || nivel > 100) {
                        System.out.print("  [Invalido] El nivel debe estar entre 0 y 100. Reingrese: ");
                        rechazosPart++;
                        totalRechazos++;
                        nivel = Double.parseDouble(sc.nextLine().replace(",", ".").trim());
                    }
                    sumaPart += nivel;
                    sumaGeneral += nivel;
                    totalValidos++;
                    if (nivel > maxPart) maxPart = nivel;
                    if (nivel < minPart) minPart = nivel;
                    if (nivel > maxGeneral) maxGeneral = nivel;
                    if (nivel < minGeneral) minGeneral = nivel;
                    if (nivel < 60) {
                        insPart++;
                        totalIns++;
                        if (nivel < 40) {
                            System.out.println("  [Aviso] Nivel critico (< 40 pts) en evaluacion " + r);
                        }
                    } else if (nivel < 75) {
                        basPart++;
                        totalBas++;
                    } else if (nivel < 90) {
                        intPart++;
                        totalInt++;
                        if (p % 2 == 0 && nivel >= 85) {
                            System.out.println("  [Destacado] Nivel intermedio alto (>= 85) en participante " + p);
                        }
                    } else {
                        avzPart++;
                        totalAvz++;
                        if (nivel == 100) {
                            System.out.println("  [Excelencia] Puntaje maximo de 100 en evaluacion " + r);
                        }
                    }
                }
                promPart = sumaPart / REGISTROS_POR_PARTICIPANTE;
                System.out.println("\n>> Resumen Parcial - Participante " + p + " <<");
                System.out.printf("Total puntos: %.2f | Promedio: %.2f | Mayor: %.2f | Menor: %.2f | Rechazos: %d%n",
                        sumaPart, promPart, maxPart, minPart, rechazosPart);
                System.out.printf("Insuf(<60): %d | Basico(60-74): %d | Intermedio(75-89): %d | Avanzado(90-100): %d%n",
                        insPart, basPart, intPart, avzPart);
            }
            promGeneral = (totalValidos > 0) ? (sumaGeneral / totalValidos) : 0;
            double base = (totalValidos > 0) ? totalValidos : 1.0;
            if (promGeneral >= 85) {
                clasificacionFinal = "PROGRESO ACADEMICO SOBRESALIENTE";
            } else if (promGeneral >= 70) {
                if (totalAvz > totalIns) {
                    clasificacionFinal = "PROGRESO SOLIDO CON TENDENCIA AVANZADA";
                } else {
                    clasificacionFinal = "PROGRESO ACEPTABLE CON REFUERZO PUNTUAL";
                }
            } else {
                if (maxGeneral >= 90) {
                    clasificacionFinal = "RENDIMIENTO IRREGULAR CON PICO AVANZADO";
                } else {
                    clasificacionFinal = "PROGRESO INSUFICIENTE - REQUIERE REFUERZO";
                }
            }
            System.out.println("\n================ INFORME GENERAL DE LA ACADEMIA ================");
            System.out.printf("Total procesado (suma de niveles): %.2f%n", sumaGeneral);
            System.out.println("Registros validos: " + totalValidos);
            System.out.println("Registros rechazados: " + totalRechazos);
            System.out.printf("Promedio general: %.2f%n", promGeneral);
            System.out.printf("Mayor valor: %.2f%n", maxGeneral);
            System.out.printf("Menor valor: %.2f%n", minGeneral);
            System.out.printf("Insuficiente: %d (%.1f%%)%n", totalIns, (totalIns * 100.0) / base);
            System.out.printf("Basico:       %d (%.1f%%)%n", totalBas, (totalBas * 100.0) / base);
            System.out.printf("Intermedio:   %d (%.1f%%)%n", totalInt, (totalInt * 100.0) / base);
            System.out.printf("Avanzado:     %d (%.1f%%)%n", totalAvz, (totalAvz * 100.0) / base);
            System.out.println("Clasificacion final: " + clasificacionFinal);

            System.out.print("\nDesea procesar otro grupo de participantes? Escriba 'si' o 'no': ");
            respuesta = sc.nextLine().trim().toLowerCase();
            while (!respuesta.equals("si") && !respuesta.equals("no")) {
                System.out.print("Respuesta invalida. Escriba 'si' para repetir o 'no' para salir: ");
                respuesta = sc.nextLine().trim().toLowerCase();
            }

        } while (respuesta.equals("si"));

        System.out.println("\nSistema de administracion de la academia cerrado. Hasta pronto.");
        sc.close();
    }
}
    


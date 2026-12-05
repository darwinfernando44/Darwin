
 import java.util.Scanner;
public class Eje12 {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int REGISTROS_POR_PARTICIPANTE = 15;

        int participantes, p, r, rechazosPart;
        double puntaje, sumaPart, promPart, maxPart, minPart;
        int novPart, intPart, avaPart, eliPart;

        int totalValidos, totalRechazos;
        double sumaGeneral, maxGeneral, minGeneral, promGeneral;
        int totalNov, totalInt, totalAva, totalEli;
        String clasificacionFinal;
        char repetir;

        do {
            System.out.print("Ingrese la cantidad de participantes a procesar : ");
            participantes = sc.nextInt();
            while (participantes < 1) {
                System.out.print("Cantidad invalida. Ingrese al menos 1 participante: ");
                participantes = sc.nextInt();
            }
            totalValidos = 0;
            totalRechazos = 0;
            sumaGeneral = 0;
            maxGeneral = -1;
            minGeneral = 999999;
            totalNov = totalInt = totalAva = totalEli = 0;
            for (p = 1; p <= participantes; p++) {
                sumaPart = 0;
                maxPart = -1;
                minPart = 999999;
                rechazosPart = 0;
                novPart = intPart = avaPart = eliPart = 0;

                System.out.println("\n--- Participante " + p + " (15 registros de puntuacion: 0 a 500) ---");
                for (r = 1; r <= REGISTROS_POR_PARTICIPANTE; r++) {
                    System.out.print("Participante " + p + " - Registro " + r + " - Puntaje (0-500): ");
                    puntaje = sc.nextDouble();
                    while (puntaje < 0 || puntaje > 500) {
                        System.out.print("  Puntaje invalido (debe ser 0 a 500). Reingrese: ");
                        rechazosPart++;
                        totalRechazos++;
                        puntaje = sc.nextDouble();
                    }

                    sumaPart += puntaje;
                    sumaGeneral += puntaje;
                    totalValidos++;
                    if (puntaje > maxPart) maxPart = puntaje;
                    if (puntaje < minPart) minPart = puntaje;
                    if (puntaje > maxGeneral) maxGeneral = puntaje;
                    if (puntaje < minGeneral) minGeneral = puntaje;
                    if (puntaje < 150) {
                        novPart++;
                        totalNov++;
                        if (puntaje < 50) {
                            System.out.println("  [Aviso] Marca inicial baja (< 50) en registro " + r);
                        }
                    } else if (puntaje <= 299) {
                        intPart++;
                        totalInt++;
                    } else if (puntaje <= 399) {
                        avaPart++;
                        totalAva++;
                    } else {
                        eliPart++;
                        totalEli++;
                        if (puntaje >= 475) {
                            if (p % 2 == 0) {
                                System.out.println("  [Destacado] Marca elite >= 475 (participante par) en registro " + r);
                            } else {
                                System.out.println("  [Destacado] Marca elite >= 475 (participante impar) en registro " + r);
                            }
                        }
                    }
                }
                promPart = sumaPart / REGISTROS_POR_PARTICIPANTE;

                // Informe parcial del participante
                System.out.println("\n>> Resumen Parcial - Participante " + p + " <<");
                System.out.printf("Total: %.2f | Promedio: %.2f | Mayor: %.2f | Menor: %.2f | Rechazos: %d%n",
                        sumaPart, promPart, maxPart, minPart, rechazosPart);
                System.out.printf("Novato(<150): %d | Intermedio(150-299): %d | Avanzado(300-399): %d | Elite(400-500): %d%n",
                        novPart, intPart, avaPart, eliPart);
            }

            promGeneral = (totalValidos > 0) ? (sumaGeneral / totalValidos) : 0;
            double base = (totalValidos > 0) ? totalValidos : 1.0;
            if (promGeneral >= 380) {
                clasificacionFinal = "DESEMPENO DEPORTIVO ELITE";
            } else if (promGeneral >= 250) {
                if (totalEli > 0) {
                    clasificacionFinal = "DESEMPENO COMPETITIVO CON MARCAS ELITE";
                } else {
                    clasificacionFinal = "DESEMPENO COMPETITIVO REGULAR";
                }
            } else {
                if (maxGeneral >= 400) {
                    clasificacionFinal = "DESEMPENO EN DESARROLLO (CON PICO ELITE)";
                } else {
                    clasificacionFinal = "DESEMPENO EN FORMACION";
                }
            }
            System.out.println("\n================ INFORME GENERAL DEL TORNEO ================");
            System.out.printf("Total procesado (suma de puntajes): %.2f%n", sumaGeneral);
            System.out.println("Registros validos: " + totalValidos);
            System.out.println("Registros rechazados: " + totalRechazos);
            System.out.printf("Promedio general: %.2f%n", promGeneral);
            System.out.printf("Mayor valor: %.2f%n", maxGeneral);
            System.out.printf("Menor valor: %.2f%n", minGeneral);
            System.out.printf("Novato:     %d (%.1f%%)%n", totalNov, (totalNov * 100.0) / base);
            System.out.printf("Intermedio: %d (%.1f%%)%n", totalInt, (totalInt * 100.0) / base);
            System.out.printf("Avanzado:   %d (%.1f%%)%n", totalAva, (totalAva * 100.0) / base);
            System.out.printf("Elite:      %d (%.1f%%)%n", totalEli, (totalEli * 100.0) / base);
            System.out.println("Clasificacion final: " + clasificacionFinal);

            System.out.print("\nDesea realizar otra ejecucion? (s/n): ");
            repetir = sc.next().toLowerCase().charAt(0);
            while (repetir != 's' && repetir != 'n') {
                System.out.print("Responda con 's' o 'n': ");
                repetir = sc.next().toLowerCase().charAt(0);
            }

        } while (repetir == 's');

        System.out.println("\nSistema de administracion de torneos finalizado. Hasta pronto.");
        sc.close();
    }
}


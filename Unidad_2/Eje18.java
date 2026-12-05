import java.util.Scanner;

public class Eje18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int REGISTROS_POR_ESTUDIANTE = 20;

        int estudiantes, e, r, rechazosEst;
        double nota, sumaEst, promEst, maxEst, minEst;
        int defEst, regEst, bueEst, excEst;

        int totalValidos, totalRechazos;
        double sumaGeneral, maxGeneral, minGeneral, promGeneral;
        int totalDef, totalReg, totalBue, totalExc;
        String clasificacionFinal;
        char opcionCierre;
        do {
            System.out.print("Indique la cantidad de estudiantes a evaluar (minimo 1): ");
            estudiantes = Integer.parseInt(sc.nextLine().trim());
            while (estudiantes < 1) {
                System.out.print("Cantidad no valida. Ingrese 1 o mas estudiantes: ");
                estudiantes = Integer.parseInt(sc.nextLine().trim());
            }
            totalValidos = 0;
            totalRechazos = 0;
            sumaGeneral = 0;
            maxGeneral = -1;
            minGeneral = 999;
            totalDef = totalReg = totalBue = totalExc = 0;
            for (e = 1; e <= estudiantes; e++) {
                sumaEst = 0;
                maxEst = -1;
                minEst = 999;
                rechazosEst = 0;
                defEst = regEst = bueEst = excEst = 0;
                System.out.println("\n=== Estudiante #" + e + " (20 calificaciones: 0 a 100 pts) ===");
                for (r = 1; r <= REGISTROS_POR_ESTUDIANTE; r++) {
                    System.out.print("  Estudiante #" + e + " - Reg " + r + " -> Promedio (0-100): ");
                    nota = Double.parseDouble(sc.nextLine().replace(",", ".").trim());
                    while (nota < 0 || nota > 100) {
                        System.out.print("  [Invalido] Debe estar entre 0 y 100. Ingrese nuevamente: ");
                        rechazosEst++;
                        totalRechazos++;
                        nota = Double.parseDouble(sc.nextLine().replace(",", ".").trim());
                    }

                    sumaEst += nota;
                    sumaGeneral += nota;
                    totalValidos++;
                    if (nota > maxEst) maxEst = nota;
                    if (nota < minEst) minEst = nota;
                    if (nota > maxGeneral) maxGeneral = nota;
                    if (nota < minGeneral) minGeneral = nota;
                    if (nota < 60) {
                        defEst++;
                        totalDef++;
                        if (nota < 35) {
                            System.out.println("    [Aviso] Calificacion critica (< 35 pts) en registro " + r);
                        }
                    } else if (nota < 75) {
                        regEst++;
                        totalReg++;
                    } else if (nota < 90) {
                        bueEst++;
                        totalBue++;
                        if (e % 2 != 0 && nota >= 85) {
                            System.out.println("    [Destacado] Buen nivel (>= 85) en estudiante impar #" + e);
                        }
                    } else {
                        excEst++;
                        totalExc++;
                        if (nota == 100) {
                            System.out.println("    [Excelencia] Puntaje maximo de 100 en registro " + r);
                        }
                    }
                }

                promEst = sumaEst / REGISTROS_POR_ESTUDIANTE;

                // Informe parcial del estudiante
                System.out.println("\n-- Informe Parcial - Estudiante #" + e + " --");
                System.out.printf("Total puntos: %.2f | Promedio: %.2f | Mayor: %.2f | Menor: %.2f | Rechazos: %d%n",
                        sumaEst, promEst, maxEst, minEst, rechazosEst);
                System.out.printf("Def(<60): %d | Reg(60-74): %d | Bue(75-89): %d | Exc(90-100): %d%n",
                        defEst, regEst, bueEst, excEst);
            }
            promGeneral = (totalValidos > 0) ? (sumaGeneral / totalValidos) : 0;
            double base = (totalValidos > 0) ? totalValidos : 1.0;
            if (promGeneral >= 85) {
                clasificacionFinal = "RENDIMIENTO ACADEMICO SOBRESALIENTE";
            } else if (promGeneral >= 70) {
                if (totalExc > totalDef) {
                    clasificacionFinal = "RENDIMIENTO SATISFACTORIO CON TENDENCIA A EXCELENCIA";
                } else {
                    clasificacionFinal = "RENDIMIENTO APROBATORIO REGULAR";
                }
            } else {
                if (maxGeneral >= 90) {
                    clasificacionFinal = "RENDIMIENTO BAJO GENERAL CON PICOS SOBRESALIENTES";
                } else {
                    clasificacionFinal = "RENDIMIENTO ACADEMICO DEFICIENTE";
                }
            }
            System.out.println("\n================ INFORME GENERAL DE CALIFICACIONES ================");
            System.out.printf("Total procesado (suma de promedios): %.2f%n", sumaGeneral);
            System.out.println("Registros validos: " + totalValidos);
            System.out.println("Registros rechazados: " + totalRechazos);
            System.out.printf("Promedio general: %.2f%n", promGeneral);
            System.out.printf("Mayor valor: %.2f%n", maxGeneral);
            System.out.printf("Menor valor: %.2f%n", minGeneral);
            System.out.printf("Deficiente: %d (%.1f%%)%n", totalDef, (totalDef * 100.0) / base);
            System.out.printf("Regular:    %d (%.1f%%)%n", totalReg, (totalReg * 100.0) / base);
            System.out.printf("Bueno:      %d (%.1f%%)%n", totalBue, (totalBue * 100.0) / base);
            System.out.printf("Excelente:  %d (%.1f%%)%n", totalExc, (totalExc * 100.0) / base);
            System.out.println("Clasificacion final: " + clasificacionFinal);
            System.out.print("\nPulse 'r' para repetir con otro lote o 'f' para finalizar: ");
            opcionCierre = sc.nextLine().trim().toLowerCase().charAt(0);
            while (opcionCierre != 'r' && opcionCierre != 'f') {
                System.out.print("Entrada invalida. Ingrese 'r' (repetir) o 'f' (finalizar): ");
                opcionCierre = sc.nextLine().trim().toLowerCase().charAt(0);
            }
        } while (opcionCierre == 'r');
        System.out.println("\nPrograma de calificaciones academicas finalizado. Hasta pronto.");
        sc.close();
    }
}


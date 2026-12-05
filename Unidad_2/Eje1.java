import java.util.Scanner;

public class Eje1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numGrupos = 0;
        while (numGrupos <= 0) {
            System.out.print("Cantidad de grupos (mayor a 0): ");
            numGrupos = sc.nextInt();
            if (numGrupos <= 0) {
                System.out.println("Error: debe ser mayor que 0.");
            }
        }

        int totalValidos = 0, totalRechazados = 0;
        double sumaGlobal = 0;
        int maxGlobal = -1, minGlobal = 101;
        int cCritico = 0, cUrgente = 0, cModerado = 0, cLeve = 0;
        int mejorGrupo = 0;
        double mejorProm = -1;
        boolean hayDatos = false;
        int opcion;
        do {
            System.out.println("\n1. Procesar grupos\n2. Ver informe general\n3. Salir");
            System.out.print("Elija una opcion: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                totalValidos = 0;
                totalRechazados = 0;
                sumaGlobal = 0;
                maxGlobal = -1;
                minGlobal = 101;
                cCritico = 0;
                cUrgente = 0;
                cModerado = 0;
                cLeve = 0;
                mejorGrupo = 0;
                mejorProm = -1;

                for (int g = 1; g <= numGrupos; g++) {
                    int sumaG = 0, validosG = 0, rechazadosG = 0;
                    int maxG = -1, minG = 101;

                    System.out.println("\n--- Grupo " + g + " ---");
                    for (int r = 1; r <= 15; r++) {
                        int puntos = 0;
                        boolean valido = false;

                        while (!valido) {
                            System.out.print("Registro " + r + " (1-100, o -1 para rechazar): ");
                            puntos = sc.nextInt();
                            if (puntos == -1 || (puntos >= 1 && puntos <= 100)) {
                                valido = true;
                            } else {
                                System.out.println("Valor invalido. Use 1..100 o -1.");
                            }
                        }

                        if (puntos == -1) {
                            rechazadosG++;
                            totalRechazados++;
                        } else {
                            validosG++;
                            totalValidos++;
                            sumaG += puntos;
                            sumaGlobal += puntos;

                            if (puntos > maxG) maxG = puntos;
                            if (puntos < minG) minG = puntos;
                            if (puntos > maxGlobal) maxGlobal = puntos;
                            if (puntos < minGlobal) minGlobal = puntos;

                            if (puntos >= 80) {
                                cCritico++;
                                if (g == 1) {
                                    System.out.println("  [Critico en primer grupo]");
                                }
                            } else if (puntos >= 50) {
                                cUrgente++;
                            } else if (puntos >= 25) {
                                cModerado++;
                            } else {
                                cLeve++;
                            }

                            if (puntos >= 90 && g % 2 != 0) {
                                System.out.println("  [Prioridad extrema en grupo impar]");
                            }
                        }
                    }

                    System.out.println("Informe parcial Grupo " + g + ": validos=" + validosG + ", rechazados=" + rechazadosG);
                    if (validosG > 0) {
                        double promG = (double) sumaG / validosG;
                        System.out.printf("  Promedio: %.2f | Max: %d | Min: %d%n", promG, maxG, minG);
                        if (promG > mejorProm) {
                            mejorProm = promG;
                            mejorGrupo = g;
                        }
                    } else {
                        System.out.println("  Sin registros validos en este grupo.");
                    }
                }
                hayDatos = true;
            }

            if ((opcion == 1 || opcion == 2) && hayDatos) {
                System.out.println("\n=== INFORME GENERAL ===");
                System.out.println("Validos: " + totalValidos + " | Rechazados: " + totalRechazados);
                if (totalValidos > 0) {
                    System.out.printf("Promedio global: %.2f | Max: %d | Min: %d%n",
                            sumaGlobal / totalValidos, maxGlobal, minGlobal);
                    System.out.printf("Critica: %.1f%% | Urgente: %.1f%% | Moderada: %.1f%% | Leve: %.1f%%%n",
                            (cCritico * 100.0) / totalValidos,
                            (cUrgente * 100.0) / totalValidos,
                            (cModerado * 100.0) / totalValidos,
                            (cLeve * 100.0) / totalValidos);
                }
                if (mejorGrupo > 0) {
                    System.out.printf("Mayor promedio: Grupo %d (%.2f)%n", mejorGrupo, mejorProm);
                }
            } else if (opcion == 2 && !hayDatos) {
                System.out.println("Primero procese datos con la opcion 1.");
            } else if (opcion != 1 && opcion != 2 && opcion != 3) {
                System.out.println("Opcion no valida.");
            }
        } while (opcion != 3);

        System.out.println("Fin del programa.");
        sc.close();
    }
}
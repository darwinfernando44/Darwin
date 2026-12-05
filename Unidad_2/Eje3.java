import java.util.Scanner;

public class Eje3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op, grupos, g, r, noches, rechazosGrupo;
        int sumaGrupo, maxGrupo, minGrupo;
        double promGrupo;
        int cortaGrupo, mediaGrupo, largaGrupo, extGrupo, espGrupo;

        // Datos guardados para consultar sin perderlos
        boolean hayDatos = false;
        int ultGrupos = 0, ultValidos = 0, ultRechazos = 0;
        int ultSuma = 0, ultMax = 0, ultMin = 999;
        double ultProm = 0;
        int ultCort = 0, ultMed = 0, ultLar = 0, ultExt = 0, ultEsp = 0;
        int mejorGrupo = 0, peorGrupo = 0;
        double mejorProm = -1, peorProm = 999;

        do {
            System.out.println("\n1. Registrar reservaciones (15 por grupo)");
            System.out.println("2. Consultar ultimo informe");
            System.out.println("3. Salir");
            System.out.print("Opcion: ");
            op = sc.nextInt();
            while (op < 1 || op > 3) {
                System.out.print("Invalida (1-3): ");
                op = sc.nextInt();
            }

            if (op == 1) {
                System.out.print("Cantidad de grupos (>= 1): ");
                grupos = sc.nextInt();
                while (grupos < 1) {
                    System.out.print("Ingrese al menos 1: ");
                    grupos = sc.nextInt();
                }
                ultGrupos = grupos;
                ultValidos = 0;
                ultRechazos = 0;
                ultSuma = 0;
                ultMax = 0;
                ultMin = 999;
                ultCort = ultMed = ultLar = ultExt = ultEsp = 0;
                mejorProm = -1;
                peorProm = 999;

                for (g = 1; g <= grupos; g++) {
                    sumaGrupo = 0;
                    maxGrupo = 0;
                    minGrupo = 999;
                    rechazosGrupo = 0;
                    cortaGrupo = mediaGrupo = largaGrupo = extGrupo = espGrupo = 0;

                    for (r = 1; r <= 15; r++) {
                        System.out.print("Grupo " + g + " - Reserva " + r + " - Noches (1-30): ");
                        noches = sc.nextInt();

                        while (noches < 1 || noches > 30) {
                            System.out.print("Fuera de rango (1-30). Reingrese: ");
                            rechazosGrupo++;
                            ultRechazos++;
                            noches = sc.nextInt();
                        }

                        sumaGrupo += noches;
                        ultSuma += noches;
                        ultValidos++;

                        if (noches > maxGrupo) maxGrupo = noches;
                        if (noches < minGrupo) minGrupo = noches;
                        if (noches > ultMax) ultMax = noches;
                        if (noches < ultMin) ultMin = noches;
                        if (noches <= 3) {
                            cortaGrupo++;
                            ultCort++;
                        } else {
                            if (noches <= 7) {
                                mediaGrupo++;
                                ultMed++;
                                if (g % 2 == 0 && noches >= 5) {
                                    espGrupo++;
                                    ultEsp++;
                                }
                            } else {
                                if (noches <= 15) {
                                    largaGrupo++;
                                    ultLar++;
                                } else {
                                    // Estadia extendida: 16 a 30 noches
                                    extGrupo++;
                                    ultExt++;
                                    // Condicion simple anidada: grupo impar y 20 noches o mas
                                    if (g % 2 != 0 && noches >= 20) {
                                        espGrupo++;
                                        ultEsp++;
                                    }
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
                    System.out.printf("Total noches: %d | Prom: %.2f | Max: %d | Min: %d | Rechazos: %d%n",
                            sumaGrupo, promGrupo, maxGrupo, minGrupo, rechazosGrupo);
                    System.out.printf("Corta(1-3):%d Media(4-7):%d Larga(8-15):%d Extendida(16-30):%d Esp:%d%n",
                            cortaGrupo, mediaGrupo, largaGrupo, extGrupo, espGrupo);
                }

                ultProm = (ultValidos > 0) ? ((double) ultSuma / ultValidos) : 0;
                hayDatos = true;
                System.out.println("\n=== INFORME GENERAL ===");
                System.out.printf("Grupos: %d | Validos: %d | Rechazos: %d%n", ultGrupos, ultValidos, ultRechazos);
                System.out.printf("Total noches: %d | Prom: %.2f | Max: %d | Min: %d%n",
                        ultSuma, ultProm, ultMax, ultMin);
                System.out.printf("Corta: %d (%.1f%%) | Media: %d (%.1f%%) | Larga: %d (%.1f%%) | Extendida: %d (%.1f%%)%n",
                        ultCort, (ultCort * 100.0) / ultValidos,
                        ultMed, (ultMed * 100.0) / ultValidos,
                        ultLar, (ultLar * 100.0) / ultValidos,
                        ultExt, (ultExt * 100.0) / ultValidos);
                System.out.printf("Especiales: %d (%.1f%%)%n", ultEsp, (ultEsp * 100.0) / ultValidos);
                System.out.printf("Mayor prom: Grupo %d (%.2f) | Menor prom: Grupo %d (%.2f)%n",
                        mejorGrupo, mejorProm, peorGrupo, peorProm);

            } else if (op == 2) {
                if (hayDatos) {
                    System.out.println("\n=== CONSULTA ULTIMO INFORME ===");
                    System.out.printf("Total noches: %d | Prom: %.2f | Max: %d | Min: %d | Rechazos: %d%n",
                            ultSuma, ultProm, ultMax, ultMin, ultRechazos);
                    System.out.printf("Corta: %d (%.1f%%) | Media: %d (%.1f%%) | Larga: %d (%.1f%%) | Extendida: %d (%.1f%%) | Esp: %d%n",
                            ultCort, (ultCort * 100.0) / ultValidos,
                            ultMed, (ultMed * 100.0) / ultValidos,
                            ultLar, (ultLar * 100.0) / ultValidos,
                            ultExt, (ultExt * 100.0) / ultValidos, ultEsp);
                    System.out.printf("Mayor prom: Grupo %d (%.2f) | Menor prom: Grupo %d (%.2f)%n",
                            mejorGrupo, mejorProm, peorGrupo, peorProm);
                } else {
                    System.out.println("Aun no hay datos registrados.");
                }
            }
        } while (op != 3);

        sc.close();
    }
}

import java.util.Scanner;
public class Eje6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op, grupos, g, r, rechazosGrupo;
        double puntaje, sumaGrupo, promGrupo, maxGrupo, minGrupo;
        int insGrupo, basGrupo, intGrupo, avzGrupo, espGrupo;
        boolean hayDatos = false;
        int ultGrupos = 0, ultValidos = 0, ultRechazos = 0;
        double ultSuma = 0, ultProm = 0, ultMax = -1, ultMin = 999;
        int ultIns = 0, ultBas = 0, ultInt = 0, ultAvz = 0, ultEsp = 0;
        int mejorGrupo = 0, peorGrupo = 0;
        double mejorProm = -1, peorProm = 999;

        do {
            System.out.println("\n1. Registrar evaluaciones");
            System.out.println("2. Consultar ultimo informe");
            System.out.println("3. Salir");
            System.out.print("Opcion: ");
            op = sc.nextInt();
            while (op < 1 || op > 3) {
                System.out.print("Invalida : ");
                op = sc.nextInt();
            }
            if (op == 1) {
                System.out.print("Ingrese los grupos : ");
                grupos = sc.nextInt();
                while (grupos < 1) {
                    System.out.print("Ingrese al menos 1: ");
                    grupos = sc.nextInt();
                }
                ultGrupos = grupos;
                ultValidos = 0;
                ultRechazos = 0;
                ultSuma = 0;
                ultMax = -1;
                ultMin = 999;
                ultIns = ultBas = ultInt = ultAvz = ultEsp = 0;
                mejorProm = -1;
                peorProm = 999;
                for (g = 1; g <= grupos; g++) {
                    sumaGrupo = 0;
                    maxGrupo = -1;
                    minGrupo = 999;
                    rechazosGrupo = 0;
                    insGrupo = basGrupo = intGrupo = avzGrupo = espGrupo = 0;

                    for (r = 1; r <= 15; r++) {
                        System.out.print("Grupo " + g + " - Reg " + r + " - Puntos (0-100): ");
                        puntaje = sc.nextDouble();

                        while (puntaje < 0 || puntaje > 100) {
                            System.out.print("Fuera de rango (0-100). Reingrese: ");
                            rechazosGrupo++;
                            ultRechazos++;
                            puntaje = sc.nextDouble();
                        }

                        sumaGrupo += puntaje;
                        ultSuma += puntaje;
                        ultValidos++;
                        if (puntaje > maxGrupo) maxGrupo = puntaje;
                        if (puntaje < minGrupo) minGrupo = puntaje;
                        if (puntaje > ultMax) ultMax = puntaje;
                        if (puntaje < ultMin) ultMin = puntaje;
                        if (puntaje < 60) {
                            insGrupo++;
                            ultIns++;
                        } else {
                            if (puntaje < 75) {
                                basGrupo++;
                                ultBas++;
                                if (g % 2 == 0 && puntaje >= 70) {
                                    espGrupo++;
                                    ultEsp++;
                                }
                            } else {
                                if (puntaje < 90) {
                                    intGrupo++;
                                    ultInt++;
                                } else {
                                    avzGrupo++;
                                    ultAvz++;
                                    if (g % 2 != 0 && puntaje == 100) {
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
                    System.out.printf("Suma: %.2f | Prom: %.2f | Max: %.2f | Min: %.2f | Rechazos: %d%n",
                            sumaGrupo, promGrupo, maxGrupo, minGrupo, rechazosGrupo);
                    System.out.printf("Insuf(<60):%d Basico(60-74):%d Intermedio(75-89):%d Avanzado(90-100):%d Esp:%d%n",
                            insGrupo, basGrupo, intGrupo, avzGrupo, espGrupo);
                }

                ultProm = (ultValidos > 0) ? (ultSuma / ultValidos) : 0;
                hayDatos = true;
                System.out.println("\n=== INFORME GENERAL ===");
                System.out.printf("Grupos: %d | Validos: %d | Rechazos: %d%n", ultGrupos, ultValidos, ultRechazos);
                System.out.printf("Suma: %.2f | Prom: %.2f | Max: %.2f | Min: %.2f%n",
                        ultSuma, ultProm, ultMax, ultMin);
                System.out.printf("Insuf: %d (%.1f%%) | Basico: %d (%.1f%%) | Intermedio: %d (%.1f%%) | Avanzado: %d (%.1f%%)%n",
                        ultIns, (ultIns * 100.0) / ultValidos,
                        ultBas, (ultBas * 100.0) / ultValidos,
                        ultInt, (ultInt * 100.0) / ultValidos,
                        ultAvz, (ultAvz * 100.0) / ultValidos);
                System.out.printf("Especiales: %d (%.1f%%)%n", ultEsp, (ultEsp * 100.0) / ultValidos);
                System.out.printf("Mayor prom: Grupo %d (%.2f) | Menor prom: Grupo %d (%.2f)%n",
                        mejorGrupo, mejorProm, peorGrupo, peorProm);

            } else if (op == 2) {
                if (hayDatos) {
                    System.out.println("\n=== CONSULTA ULTIMO INFORME ===");
                    System.out.printf("Suma: %.2f | Prom: %.2f | Max: %.2f | Min: %.2f | Rechazos: %d%n",
                            ultSuma, ultProm, ultMax, ultMin, ultRechazos);
                    System.out.printf("Insuf: %d (%.1f%%) | Basico: %d (%.1f%%) | Intermedio: %d (%.1f%%) | Avanzado: %d (%.1f%%) | Esp: %d%n",
                            ultIns, (ultIns * 100.0) / ultValidos,
                            ultBas, (ultBas * 100.0) / ultValidos,
                            ultInt, (ultInt * 100.0) / ultValidos,
                            ultAvz, (ultAvz * 100.0) / ultValidos, ultEsp);
                    System.out.printf("Mayor prom: Grupo %d (%.2f) | Menor prom: Grupo %d (%.2f)%n",
                            mejorGrupo, mejorProm, peorGrupo, peorProm);
                } else {
                    System.out.println("Aun no hay datos registrados.");
                }
            }
        } while (op != 3);
        System.out.println("FIn del programa");

        sc.close();
    }
}
    


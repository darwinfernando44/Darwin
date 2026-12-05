import java.util.Scanner;

public class Eje2{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op, grupos, g, r, rechazosGrupo;
        double puntaje, sumaGrupo, promGrupo, maxGrupo, minGrupo;
        int novatoGrupo, interGrupo, avanGrupo, eliteGrupo, espGrupo;
        boolean hayDatos = false;
        int ultGrupos = 0, ultValidos = 0, ultRechazos = 0;
        double ultSuma = 0, ultProm = 0, ultMax = -1, ultMin = 999999;
        int ultNov = 0, ultInt = 0, ultAva = 0, ultEli = 0, ultEsp = 0;
        int mejorGrupo = 0, peorGrupo = 0;
        double mejorProm = -1, peorProm = 999999;

        do {
            System.out.println("\n1. Nuevo torneo ");
            System.out.println("2. Consultar ultimo informe");
            System.out.println("3. Salir");
            System.out.print("Opcion: ");
            op = sc.nextInt();
            while (op < 1 || op > 3) {
                System.out.print("Invalida (1-3): ");
                op = sc.nextInt();
            }

            if (op == 1) {
                System.out.print("Cantidad de grupos (mayor a 0): ");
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
                ultMin = 999999;
                ultNov = ultInt = ultAva = ultEli = ultEsp = 0;
                mejorProm = -1;
                peorProm = 999999;

                for (g = 1; g <= grupos; g++) {
                    sumaGrupo = 0;
                    maxGrupo = -1;
                    minGrupo = 999999;
                    rechazosGrupo = 0;
                    novatoGrupo = interGrupo = avanGrupo = eliteGrupo = espGrupo = 0;

                    for (r = 1; r <= 15; r++) {
                        System.out.print("Grupo " + g + " - Reg " + r + " (0-500): ");
                        puntaje = sc.nextDouble();

                        while (puntaje < 0 || puntaje > 500) {
                            System.out.print("Fuera de rango (0-500). Reingrese: ");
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

                        // Clasificacion anidada
                        if (puntaje < 150) {
                            novatoGrupo++;
                            ultNov++;
                        } else {
                            if (puntaje <= 299) {
                                interGrupo++;
                                ultInt++;
                                if (g % 2 == 0 && puntaje >= 250) {
                                    espGrupo++;
                                    ultEsp++;
                                }
                            } else {
                                if (puntaje <= 399) {
                                    avanGrupo++;
                                    ultAva++;
                                } else {
                                    eliteGrupo++;
                                    ultEli++;
                                    if (g % 2 != 0 && puntaje >= 450) {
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
                    System.out.println("\n--- Informe Grupo " + g + " ---");
                    System.out.printf("Suma: %.2f | Prom: %.2f | Max: %.2f | Min: %.2f | Rechazos: %d%n",
                            sumaGrupo, promGrupo, maxGrupo, minGrupo, rechazosGrupo);
                    System.out.printf("Nov:%d Int:%d Ava:%d Eli:%d Esp:%d%n",
                            novatoGrupo, interGrupo, avanGrupo, eliteGrupo, espGrupo);
                }

                ultProm = (ultValidos > 0) ? (ultSuma / ultValidos) : 0;
                hayDatos = true;

                System.out.println("\n=== INFORME GENERAL ===");
                System.out.printf("Grupos: %d | Validos: %d | Rechazos: %d%n", ultGrupos, ultValidos, ultRechazos);
                System.out.printf("Total: %.2f | Prom: %.2f | Max: %.2f | Min: %.2f%n", ultSuma, ultProm, ultMax, ultMin);
                System.out.printf("Nov: %d (%.1f%%) | Int: %d (%.1f%%) | Ava: %d (%.1f%%) | Eli: %d (%.1f%%)%n",
                        ultNov, (ultNov * 100.0) / ultValidos,
                        ultInt, (ultInt * 100.0) / ultValidos,
                        ultAva, (ultAva * 100.0) / ultValidos,
                        ultEli, (ultEli * 100.0) / ultValidos);
                System.out.printf("Especiales: %d (%.1f%%)%n", ultEsp, (ultEsp * 100.0) / ultValidos);
                System.out.printf("Mejor: Grupo %d (%.2f) | Peor: Grupo %d (%.2f)%n",
                        mejorGrupo, mejorProm, peorGrupo, peorProm);

            } else if (op == 2) {
                if (hayDatos) {
                    System.out.println("\n=== CONSULTA ULTIMO TORNEO ===");
                    System.out.printf("Total: %.2f | Prom: %.2f | Max: %.2f | Min: %.2f | Rechazos: %d%n",
                            ultSuma, ultProm, ultMax, ultMin, ultRechazos);
                    System.out.printf("Nov: %d (%.1f%%) | Int: %d (%.1f%%) | Ava: %d (%.1f%%) | Eli: %d (%.1f%%) | Esp: %d%n",
                            ultNov, (ultNov * 100.0) / ultValidos,
                            ultInt, (ultInt * 100.0) / ultValidos,
                            ultAva, (ultAva * 100.0) / ultValidos,
                            ultEli, (ultEli * 100.0) / ultValidos, ultEsp);
                    System.out.printf("Mejor: Grupo %d (%.2f) | Peor: Grupo %d (%.2f)%n",
                            mejorGrupo, mejorProm, peorGrupo, peorProm);
                } else {
                    System.out.println("Aun no hay datos registrados.");
                }
            }
        } while (op != 3);

        sc.close();
    }
}
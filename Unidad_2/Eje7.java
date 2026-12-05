import java.util.Scanner;

public class Eje7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op, grupos, g, r, paquetes, rechazosGrupo;
        int sumaGrupo, maxGrupo, minGrupo;
        double promGrupo;
        int bajaGrupo, regGrupo, altaGrupo, picoGrupo, espGrupo;
        boolean hayDatos = false;
        int ultGrupos = 0, ultValidos = 0, ultRechazos = 0;
        int ultSuma = 0, ultMax = -1, ultMin = 999999;
        double ultProm = 0;
        int ultBaj = 0, ultReg = 0, ultAlt = 0, ultPic = 0, ultEsp = 0;
        int mejorGrupo = 0, peorGrupo = 0;
        double mejorProm = -1, peorProm = 999999;

        do {
            System.out.println("\n1. Registrar entregas");
            System.out.println("2. Consultar ultimo informe");
            System.out.println("3. Salir");
            System.out.print("Opcion: ");
            op = sc.nextInt();
            while (op < 1 || op > 3) {
                System.out.print("Invalida : ");
                op = sc.nextInt();
            }

            if (op == 1) {
                System.out.print("Cantidad de grupos : ");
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
                ultBaj = ultReg = ultAlt = ultPic = ultEsp = 0;
                mejorProm = -1;
                peorProm = 999999;

                for (g = 1; g <= grupos; g++) {
                    sumaGrupo = 0;
                    maxGrupo = -1;
                    minGrupo = 999999;
                    rechazosGrupo = 0;
                    bajaGrupo = regGrupo = altaGrupo = picoGrupo = espGrupo = 0;

                    for (r = 1; r <= 15; r++) {
                        System.out.print("Grupo " + g + " - Reg " + r + " - Paquetes (0-500): ");
                        paquetes = sc.nextInt();

                        while (paquetes < 0 || paquetes > 500) {
                            System.out.print("Fuera de rango (0-500). Reingrese: ");
                            rechazosGrupo++;
                            ultRechazos++;
                            paquetes = sc.nextInt();
                        }

                        sumaGrupo += paquetes;
                        ultSuma += paquetes;
                        ultValidos++;

                        if (paquetes > maxGrupo) maxGrupo = paquetes;
                        if (paquetes < minGrupo) minGrupo = paquetes;
                        if (paquetes > ultMax) ultMax = paquetes;
                        if (paquetes < ultMin) ultMin = paquetes;
                        if (paquetes < 100) {
                            bajaGrupo++;
                            ultBaj++;
                        } else {
                            if (paquetes <= 249) {
                                regGrupo++;
                                ultReg++;
                                if (g % 2 == 0 && paquetes >= 200) {
                                    espGrupo++;
                                    ultEsp++;
                                }
                            } else {
                                if (paquetes <= 399) {
                                    altaGrupo++;
                                    ultAlt++;
                                } else {
                                    picoGrupo++;
                                    ultPic++;
                                    if (g % 2 != 0 && paquetes >= 450) {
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

                    // Informe parcial al finalizar cada grupo
                    System.out.println("\n--- Informe Parcial Grupo " + g + " ---");
                    System.out.printf("Total paquetes: %d | Prom: %.2f | Max: %d | Min: %d | Rechazos: %d%n",
                            sumaGrupo, promGrupo, maxGrupo, minGrupo, rechazosGrupo);
                    System.out.printf("Baja(<100):%d Regular(100-249):%d Alta(250-399):%d Pico(400-500):%d Esp:%d%n",
                            bajaGrupo, regGrupo, altaGrupo, picoGrupo, espGrupo);
                }

                ultProm = (ultValidos > 0) ? ((double) ultSuma / ultValidos) : 0;
                hayDatos = true;
                System.out.println("\n=== INFORME GENERAL ===");
                System.out.printf("Grupos: %d | Validos: %d | Rechazos: %d%n", ultGrupos, ultValidos, ultRechazos);
                System.out.printf("Total paquetes: %d | Prom: %.2f | Max: %d | Min: %d%n",
                        ultSuma, ultProm, ultMax, ultMin);
                System.out.printf("Baja: %d (%.1f%%) | Regular: %d (%.1f%%) | Alta: %d (%.1f%%) | Pico: %d (%.1f%%)%n",
                        ultBaj, (ultBaj * 100.0) / ultValidos,
                        ultReg, (ultReg * 100.0) / ultValidos,
                        ultAlt, (ultAlt * 100.0) / ultValidos,
                        ultPic, (ultPic * 100.0) / ultValidos);
                System.out.printf("Especiales: %d (%.1f%%)%n", ultEsp, (ultEsp * 100.0) / ultValidos);
                System.out.printf("Mayor prom: Grupo %d (%.2f) | Menor prom: Grupo %d (%.2f)%n",
                        mejorGrupo, mejorProm, peorGrupo, peorProm);

            } else if (op == 2) {
                if (hayDatos) {
                    System.out.println("\n=== CONSULTA ULTIMO INFORME ===");
                    System.out.printf("Total paquetes: %d | Prom: %.2f | Max: %d | Min: %d | Rechazos: %d%n",
                            ultSuma, ultProm, ultMax, ultMin, ultRechazos);
                    System.out.printf("Baja: %d (%.1f%%) | Regular: %d (%.1f%%) | Alta: %d (%.1f%%) | Pico: %d (%.1f%%) | Esp: %d%n",
                            ultBaj, (ultBaj * 100.0) / ultValidos,
                            ultReg, (ultReg * 100.0) / ultValidos,
                            ultAlt, (ultAlt * 100.0) / ultValidos,
                            ultPic, (ultPic * 100.0) / ultValidos, ultEsp);
                    System.out.printf("Mayor prom: Grupo %d (%.2f) | Menor prom: Grupo %d (%.2f)%n",
                            mejorGrupo, mejorProm, peorGrupo, peorProm);
                } else {
                    System.out.println("Aun no hay datos registrados.");
                }
            }
        } while (op != 3);
        System.out.println("Usted salio del programa");

        sc.close();
    }
}
    

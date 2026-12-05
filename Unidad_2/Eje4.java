import java.util.Scanner;

public class Eje4{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op, grupos, g, r, rechazosGrupo;
        double horas, sumaGrupo, promGrupo, maxGrupo, minGrupo;
        int bajaGrupo, regularGrupo, plenaGrupo, extraGrupo, espGrupo;
        boolean hayDatos = false;
        int ultGrupos = 0, ultValidos = 0, ultRechazos = 0;
        double ultSuma = 0, ultProm = 0, ultMax = -1, ultMin = 999999;
        int ultBaja = 0, ultReg = 0, ultPle = 0, ultExt = 0, ultEsp = 0;
        int mejorGrupo = 0, peorGrupo = 0;
        double mejorProm = -1, peorProm = 999999;

        do {
            System.out.println("\n1. Registrar asistencia ");
            System.out.println("2. Consultar ultimo informe");
            System.out.println("3. Salir");
            System.out.print("Opcion: ");
            op = sc.nextInt();
            while (op < 1 || op > 3) {
                System.out.print("Invalida debe ser de 1 a 3 : ");
                op = sc.nextInt();
            }

            if (op == 1) {
                System.out.print("Ingrese el numero de grupos : ");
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
                ultBaja = ultReg = ultPle = ultExt = ultEsp = 0;
                mejorProm = -1;
                peorProm = 999999;

                for (g = 1; g <= grupos; g++) {
                    sumaGrupo = 0;
                    maxGrupo = -1;
                    minGrupo = 999999;
                    rechazosGrupo = 0;
                    bajaGrupo = regularGrupo = plenaGrupo = extraGrupo = espGrupo = 0;

                    for (r = 1; r <= 15; r++) {
                        System.out.print("Grupo " + g + " - Reg " + r + " - Horas (0-240): ");
                        horas = sc.nextDouble();

                        while (horas < 0 || horas > 240) {
                            System.out.print("Fuera de rango (0-240). Reingrese: ");
                            rechazosGrupo++;
                            ultRechazos++;
                            horas = sc.nextDouble();
                        }

                        sumaGrupo += horas;
                        ultSuma += horas;
                        ultValidos++;

                        if (horas > maxGrupo) maxGrupo = horas;
                        if (horas < minGrupo) minGrupo = horas;
                        if (horas > ultMax) ultMax = horas;
                        if (horas < ultMin) ultMin = horas;
                        if (horas < 80) {
                            bajaGrupo++;
                            ultBaja++;
                        } else {
                            if (horas < 160) {
                                regularGrupo++;
                                ultReg++;
                                if (g % 2 == 0 && horas >= 120) {
                                    espGrupo++;
                                    ultEsp++;
                                }
                            } else {
                                if (horas <= 180) {
                                    plenaGrupo++;
                                    ultPle++;
                                } else {
                                    extraGrupo++;
                                    ultExt++;
                                    if (g % 2 != 0 && horas >= 200) {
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
                    }if (promGrupo < peorProm) {
                        peorProm = promGrupo;
                        peorGrupo = g;
                    }
                    System.out.println("\n--- Informe Parcial Grupo " + g + " ---");
                    System.out.printf("Total horas: %.2f | Prom: %.2f | Max: %.2f | Min: %.2f | Rechazos: %d%n",
                            sumaGrupo, promGrupo, maxGrupo, minGrupo, rechazosGrupo);
                    System.out.printf("Baja(<80):%d Regular(80-159):%d Plena(160-180):%d Extra(>180):%d Esp:%d%n",
                            bajaGrupo, regularGrupo, plenaGrupo, extraGrupo, espGrupo);
                }

                ultProm = (ultValidos > 0) ? (ultSuma / ultValidos) : 0;
                hayDatos = true;
                System.out.println("\n=== INFORME GENERAL ===");
                System.out.printf("Grupos: %d | Validos: %d | Rechazos: %d%n", ultGrupos, ultValidos, ultRechazos);
                System.out.printf("Total horas: %.2f | Prom: %.2f | Max: %.2f | Min: %.2f%n",
                        ultSuma, ultProm, ultMax, ultMin);
                System.out.printf("Baja: %d (%.1f%%) | Regular: %d (%.1f%%) | Plena: %d (%.1f%%) | Extra: %d (%.1f%%)%n",
                        ultBaja, (ultBaja * 100.0) / ultValidos,
                        ultReg, (ultReg * 100.0) / ultValidos,
                        ultPle, (ultPle * 100.0) / ultValidos,
                        ultExt, (ultExt * 100.0) / ultValidos);
                System.out.printf("Especiales: %d (%.1f%%)%n", ultEsp, (ultEsp * 100.0) / ultValidos);
                System.out.printf("Mayor prom: Grupo %d (%.2f) | Menor prom: Grupo %d (%.2f)%n",
                        mejorGrupo, mejorProm, peorGrupo, peorProm);

            } else if (op == 2) {
                if (hayDatos) {
                    System.out.println("\n=== CONSULTA ULTIMO INFORME ===");
                    System.out.printf("Total horas: %.2f | Prom: %.2f | Max: %.2f | Min: %.2f | Rechazos: %d%n",
                            ultSuma, ultProm, ultMax, ultMin, ultRechazos);
                    System.out.printf("Baja: %d (%.1f%%) | Regular: %d (%.1f%%) | Plena: %d (%.1f%%) | Extra: %d (%.1f%%) | Esp: %d%n",
                            ultBaja, (ultBaja * 100.0) / ultValidos,
                            ultReg, (ultReg * 100.0) / ultValidos,
                            ultPle, (ultPle * 100.0) / ultValidos,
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

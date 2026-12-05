
import java.util.Scanner;
public class Eje8 {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int REGISTROS_POR_GRUPO = 20;

        int opcion, cantGrupos, g, r, rechazosGrupo;
        double nota, sumaGrupo, promGrupo, maxGrupo, minGrupo;
        int defGrupo, regGrupo, bueGrupo, excGrupo, espGrupo;

        boolean hayRegistro = false;
        int ultGrupos = 0, ultValidos = 0, ultRechazos = 0;
        double ultSuma = 0, ultProm = 0, ultMax = -1, ultMin = 999;
        int ultDef = 0, ultReg = 0, ultBue = 0, ultExc = 0, ultEsp = 0;
        int mejorGrupo = 0, peorGrupo = 0;
        double mejorProm = -1, peorProm = 999;

        do {
            System.out.println("\n=== CONTROL DE CALIFICACIONES ACADEMICAS ===");
            System.out.println("1. Procesar grupos ");
            System.out.println("2. Consultar ultimo informe general");
            System.out.println("3. Salir");
            System.out.print("Elija una opcion: ");
            opcion = sc.nextInt();

            while (opcion < 1 || opcion > 3) {
                System.out.print("Opcion no valida (1-3). Intente de nuevo: ");
                opcion = sc.nextInt();
            }

            if (opcion == 1) {
                System.out.print("Numero de grupos : ");
                cantGrupos = sc.nextInt();
                while (cantGrupos < 1) {
                    System.out.print("Debe haber al menos 1 grupo: ");
                    cantGrupos = sc.nextInt();
                }

                ultGrupos = cantGrupos;
                ultValidos = 0;
                ultRechazos = 0;
                ultSuma = 0;
                ultMax = -1;
                ultMin = 999;
                ultDef = ultReg = ultBue = ultExc = ultEsp = 0;
                mejorProm = -1;
                peorProm = 999;
                mejorGrupo = peorGrupo = 0;

                for (g = 1; g <= cantGrupos; g++) {
                    sumaGrupo = 0;
                    maxGrupo = -1;
                    minGrupo = 999;
                    rechazosGrupo = 0;
                    defGrupo = regGrupo = bueGrupo = excGrupo = espGrupo = 0;

                    for (r = 1; r <= REGISTROS_POR_GRUPO; r++) {
                        System.out.print("Grupo " + g + " | Estudiante " + r + " | Nota (0-100): ");
                        nota = sc.nextDouble();

                        while (nota < 0 || nota > 100) {
                            System.out.print("  Dato rechazado (fuera de 0-100). Ingrese de nuevo: ");
                            rechazosGrupo++;
                            ultRechazos++;
                            nota = sc.nextDouble();
                        }
                        sumaGrupo += nota;
                        ultSuma += nota;
                        ultValidos++;
                        if (nota > maxGrupo) maxGrupo = nota;
                        if (nota < minGrupo) minGrupo = nota;
                        if (nota > ultMax) ultMax = nota;
                        if (nota < ultMin) ultMin = nota;
                        if (nota < 60) {
                            defGrupo++;
                            ultDef++;
                            if (g % 2 != 0 && nota < 30) {
                                espGrupo++;
                                ultEsp++;
                            }
                        } else if (nota < 75) {
                            regGrupo++;
                            ultReg++;
                        } else if (nota < 90) {
                            bueGrupo++;
                            ultBue++;
                            if (g % 2 == 0 && nota >= 85) {
                                espGrupo++;
                                ultEsp++;
                            }
                        } else {
                            excGrupo++;
                            ultExc++;
                            if (g % 2 != 0 && nota == 100) {
                                espGrupo++;
                                ultEsp++;
                            }
                        }
                    }
                    promGrupo = sumaGrupo / REGISTROS_POR_GRUPO;
                    if (promGrupo > mejorProm) {
                        mejorProm = promGrupo;
                        mejorGrupo = g;
                    }
                    if (promGrupo < peorProm) {
                        peorProm = promGrupo;
                        peorGrupo = g;
                    }

                    System.out.println("\n--- Informe Parcial - Grupo " + g + " ---");
                    System.out.printf("Suma: %.2f | Promedio: %.2f | Max: %.2f | Min: %.2f | Rechazos: %d%n",
                            sumaGrupo, promGrupo, maxGrupo, minGrupo, rechazosGrupo);
                    System.out.printf("Def(<60): %d | Reg(60-74): %d | Bue(75-89): %d | Exc(90-100): %d | Esp: %d%n",
                            defGrupo, regGrupo, bueGrupo, excGrupo, espGrupo);
                }

                ultProm = (ultValidos > 0) ? (ultSuma / ultValidos) : 0;
                hayRegistro = true;

                System.out.println("\n================ INFORME GENERAL ================");
                System.out.printf("Grupos: %d | Registros validos: %d | Rechazos: %d%n",
                        ultGrupos, ultValidos, ultRechazos);
                System.out.printf("Suma total: %.2f | Promedio general: %.2f%n", ultSuma, ultProm);
                System.out.printf("Nota maxima: %.2f | Nota minima: %.2f%n", ultMax, ultMin);
                System.out.printf("Deficiente: %d (%.1f%%)%n", ultDef, (ultDef * 100.0) / ultValidos);
                System.out.printf("Regular:    %d (%.1f%%)%n", ultReg, (ultReg * 100.0) / ultValidos);
                System.out.printf("Bueno:      %d (%.1f%%)%n", ultBue, (ultBue * 100.0) / ultValidos);
                System.out.printf("Excelente:  %d (%.1f%%)%n", ultExc, (ultExc * 100.0) / ultValidos);
                System.out.printf("Especiales: %d (%.1f%%)%n", ultEsp, (ultEsp * 100.0) / ultValidos);
                System.out.printf("Mayor promedio: Grupo %d (%.2f) | Menor promedio: Grupo %d (%.2f)%n",
                        mejorGrupo, mejorProm, peorGrupo, peorProm);

            } else if (opcion == 2) {
                if (hayRegistro) {
                    System.out.println("\n=========== CONSULTA ULTIMO INFORME ===========");
                    System.out.printf("Grupos: %d | Registros validos: %d | Rechazos: %d%n",
                            ultGrupos, ultValidos, ultRechazos);
                    System.out.printf("Suma total: %.2f | Promedio general: %.2f%n", ultSuma, ultProm);
                    System.out.printf("Nota maxima: %.2f | Nota minima: %.2f%n", ultMax, ultMin);
                    System.out.printf("Deficiente: %d (%.1f%%)%n", ultDef, (ultDef * 100.0) / ultValidos);
                    System.out.printf("Regular:    %d (%.1f%%)%n", ultReg, (ultReg * 100.0) / ultValidos);
                    System.out.printf("Bueno:      %d (%.1f%%)%n", ultBue, (ultBue * 100.0) / ultValidos);
                    System.out.printf("Excelente:  %d (%.1f%%)%n", ultExc, (ultExc * 100.0) / ultValidos);
                    System.out.printf("Especiales: %d (%.1f%%)%n", ultEsp, (ultEsp * 100.0) / ultValidos);
                    System.out.printf("Mayor promedio: Grupo %d (%.2f) | Menor promedio: Grupo %d (%.2f)%n",
                            mejorGrupo, mejorProm, peorGrupo, peorProm);
                } else {
                    System.out.println("Todavia no se ha procesado ningun grupo en esta sesion.");
                }
            }

        } while (opcion != 3);
        System.out.println("Proceso finalizado. Gracias por utilizar el sistema");
        sc.close();
    }
}


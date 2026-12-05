import java.util.Scanner;

public class Eje10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int REGISTROS = 20;

        int opcion, grupos, g, r, rechazosGrupo;
        int stock, sumaGrupo, maxGrupo, minGrupo;
        double promGrupo;
        int agotGrupo, bajoGrupo, optGrupo, excGrupo, espGrupo;
        boolean hayDatos = false;
        boolean verGeneral;
        int ultGrupos = 0, ultValidos = 0, ultRechazos = 0;
        int ultSuma = 0, ultMax = -1, ultMin = 999999;
        double ultProm = 0;
        int ultAgo = 0, ultBaj = 0, ultOpt = 0, ultExc = 0, ultEsp = 0;
        int grupoMayorProm = 0, grupoMenorProm = 0;
        double mayorProm = -1, menorProm = 999999;

        do {
            verGeneral = false;
            System.out.println("1. Procesar grupos de stock (20 productos por grupo)");
            System.out.println("2. Consultar ultimo informe general");
            System.out.println("3. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            while (opcion < 1 || opcion > 3) {
                System.out.print("Opcion invalida : ");
                opcion = sc.nextInt();
            }

            if (opcion == 1) {
                System.out.print("Cantidad de grupos : ");
                grupos = sc.nextInt();
                while (grupos < 1) {
                    System.out.print("Ingrese al menos 1 grupo: ");
                    grupos = sc.nextInt();
                }
                ultGrupos = grupos;
                ultValidos = 0;
                ultRechazos = 0;
                ultSuma = 0;
                ultMax = -1;
                ultMin = 999999;
                ultAgo = ultBaj = ultOpt = ultExc = ultEsp = 0;
                mayorProm = -1;
                menorProm = 999999;
                grupoMayorProm = grupoMenorProm = 0;
                for (g = 1; g <= grupos; g++) {
                    sumaGrupo = 0;
                    maxGrupo = -1;
                    minGrupo = 999999;
                    rechazosGrupo = 0;
                    agotGrupo = bajoGrupo = optGrupo = excGrupo = espGrupo = 0;
                    for (r = 1; r <= REGISTROS; r++) {
                        System.out.print("Grupo " + g + " | Prod " + r + " | Stock (0-1000): ");
                        stock = sc.nextInt();
                        while (stock < 0 || stock > 1000) {
                            System.out.print("  [RECHAZADO] Fuera de 0-1000. Reingrese stock: ");
                            rechazosGrupo++;
                            ultRechazos++;
                            stock = sc.nextInt();
                        }

                        sumaGrupo += stock;
                        ultSuma += stock;
                        ultValidos++;
                        if (stock > maxGrupo) maxGrupo = stock;
                        if (stock < minGrupo) minGrupo = stock;
                        if (stock > ultMax) ultMax = stock;
                        if (stock < ultMin) ultMin = stock;
                        if (stock == 0) {
                            agotGrupo++;
                            ultAgo++;
                            if (g % 2 == 0) {
                                espGrupo++;
                                ultEsp++;
                            }
                        } else if (stock < 200) {
                            bajoGrupo++;
                            ultBaj++;
                        } else if (stock <= 700) {
                            optGrupo++;
                            ultOpt++;
                            if (g % 2 != 0 && stock >= 500) {
                                espGrupo++;
                                ultEsp++;
                            }
                        } else {
                            excGrupo++;
                            ultExc++;
                            if (g % 2 == 0 && stock >= 900) {
                                espGrupo++;
                                ultEsp++;
                            }
                        }
                    }

                    promGrupo = (double) sumaGrupo / REGISTROS;
                    if (promGrupo > mayorProm) {
                        mayorProm = promGrupo;
                        grupoMayorProm = g;
                    }
                    if (promGrupo < menorProm) {
                        menorProm = promGrupo;
                        grupoMenorProm = g;
                    }
                    System.out.println("\n--- Informe Parcial - Grupo " + g + " ---");
                    System.out.printf("Unidades: %d | Promedio: %.2f | Max: %d | Min: %d | Rechazos: %d%n",
                            sumaGrupo, promGrupo, maxGrupo, minGrupo, rechazosGrupo);
                    System.out.printf("Agotado(0):%d Bajo(1-199):%d Optimo(200-700):%d Exceso(701-1000):%d Esp:%d%n",
                            agotGrupo, bajoGrupo, optGrupo, excGrupo, espGrupo);
                }

                ultProm = (ultValidos > 0) ? ((double) ultSuma / ultValidos) : 0;
                hayDatos = true;
                verGeneral = true;

            } else if (opcion == 2) {
                if (hayDatos) {
                    verGeneral = true;
                } else {
                    System.out.println("Todavia no hay datos registrados para consultar.");
                }
            }
            if (verGeneral) {
                double denom = (ultValidos > 0) ? ultValidos : 1.0;
                System.out.println("\n================ INFORME GENERAL ================");
                System.out.printf("Grupos: %d | Registros validos: %d | Rechazos: %d%n",
                        ultGrupos, ultValidos, ultRechazos);
                System.out.printf("Total unidades: %d | Promedio general: %.2f%n", ultSuma, ultProm);
                System.out.printf("Stock maximo: %d | Stock minimo: %d%n", ultMax, ultMin);
                System.out.printf("Agotado: %d (%.1f%%)%n", ultAgo, (ultAgo * 100.0) / denom);
                System.out.printf("Bajo:    %d (%.1f%%)%n", ultBaj, (ultBaj * 100.0) / denom);
                System.out.printf("Optimo:  %d (%.1f%%)%n", ultOpt, (ultOpt * 100.0) / denom);
                System.out.printf("Exceso:  %d (%.1f%%)%n", ultExc, (ultExc * 100.0) / denom);
                System.out.printf("Especial:%d (%.1f%%)%n", ultEsp, (ultEsp * 100.0) / denom);
                System.out.printf("Mayor promedio: Grupo %d (%.2f) | Menor promedio: Grupo %d (%.2f)%n",
                        grupoMayorProm, mayorProm, grupoMenorProm, menorProm);
            }

        } while (opcion != 3);
        System.out.println("Sistema de administracion de inventario cerrado.");
        System.out.println("Gracias por utilizar el programa. Hasta pronto.");

        sc.close();
    }
}
    


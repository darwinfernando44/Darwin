import java.util.Scanner;

public class Eje19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int REGISTROS_POR_VENDEDOR = 20;

        int vendedores, v, r, rechazosVend;
        double venta, sumaVend, promVend, maxVend, minVend;
        int bajVend, metVend, altVend, topVend;
        int totalValidos, totalRechazos;
        double sumaGeneral, maxGeneral, minGeneral, promGeneral;
        int totalBaj, totalMet, totalAlt, totalTop;
        String clasificacionFinal;
        char controlCierre;
        do {
            System.out.print("Ingrese la cantidad de vendedores a procesar (>= 1): ");
            vendedores = Integer.parseInt(sc.next().trim());
            while (vendedores < 1) {
                System.out.print("Cantidad invalida. Ingrese 1 o mas vendedores: ");
                vendedores = Integer.parseInt(sc.next().trim());
            }
            totalValidos = 0;
            totalRechazos = 0;
            sumaGeneral = 0;
            maxGeneral = 0;
            minGeneral = 9999999;
            totalBaj = totalMet = totalAlt = totalTop = 0;
            for (v = 1; v <= vendedores; v++) {
                sumaVend = 0;
                maxVend = 0;
                minVend = 9999999;
                rechazosVend = 0;
                bajVend = metVend = altVend = topVend = 0;
                System.out.println("\n=== Vendedor #" + v + " (20 registros de venta: $100 a $5000) ===");
                for (r = 1; r <= REGISTROS_POR_VENDEDOR; r++) {
                    System.out.print("  Vendedor #" + v + " - Reg " + r + " -> Venta USD (100-5000): ");
                    venta = Double.parseDouble(sc.next().replace(",", ".").trim());
                    while (venta < 100 || venta > 5000) {
                        System.out.print("  [Invalido] Debe estar entre $100 y $5000. Reingrese: ");
                        rechazosVend++;
                        totalRechazos++;
                        venta = Double.parseDouble(sc.next().replace(",", ".").trim());
                    }
                    sumaVend += venta;
                    sumaGeneral += venta;
                    totalValidos++;
                    if (venta > maxVend) maxVend = venta;
                    if (venta < minVend) minVend = venta;
                    if (venta > maxGeneral) maxGeneral = venta;
                    if (venta < minGeneral) minGeneral = venta;

                    if (venta < 1000) {
                        bajVend++;
                        totalBaj++;
                        if (venta < 250) {
                            System.out.println("    [Aviso] Venta baja (< $250) en registro " + r);
                        }
                    } else if (venta < 2500) {
                        metVend++;
                        totalMet++;
                    } else if (venta < 4000) {
                        altVend++;
                        totalAlt++;
                        if (v % 2 == 0 && venta >= 3500) {
                            System.out.println("    [Destacado] Venta alta (>= $3500) en vendedor #" + v);
                        }
                    } else {
                        topVend++;
                        totalTop++;
                        if (venta == 5000) {
                            System.out.println("    [Maximo] Tope de $5000 registrado en registro " + r);
                        }
                    }
                }

                promVend = sumaVend / REGISTROS_POR_VENDEDOR;
                System.out.println("\n-- Informe Parcial - Vendedor #" + v + " --");
                System.out.printf("Total vendido: $%.2f | Promedio: $%.2f | Mayor: $%.2f | Menor: $%.2f | Rechazos: %d%n",
                        sumaVend, promVend, maxVend, minVend, rechazosVend);
                System.out.printf("Baja(100-999): %d | Meta(1000-2499): %d | Alta(2500-3999): %d | Top(4000-5000): %d%n",
                        bajVend, metVend, altVend, topVend);
            }

            promGeneral = (totalValidos > 0) ? (sumaGeneral / totalValidos) : 0;
            double base = (totalValidos > 0) ? totalValidos : 1.0;
            if (promGeneral >= 3500) {
                clasificacionFinal = "RENDIMIENTO COMERCIAL DE ALTA PERFORMANCE";
            } else if (promGeneral >= 1800) {
                if (totalTop > totalBaj) {
                    clasificacionFinal = "RENDIMIENTO COMERCIAL SOLIDO CON VENTAS TOP";
                } else {
                    clasificacionFinal = "RENDIMIENTO COMERCIAL INTERMEDIO ESTABLE";
                }
            } else {
                if (maxGeneral >= 4000) {
                    clasificacionFinal = "RENDIMIENTO BAJO PROMEDIO CON PICOS TOP";
                } else {
                    clasificacionFinal = "RENDIMIENTO COMERCIAL BAJO - REQUIERE PLAN DE ACCION";
                }
            }
            System.out.println("\n================ INFORME GENERAL DE VENTAS COMERCIALES ================");
            System.out.printf("Total procesado (ventas acumuladas): $%.2f%n", sumaGeneral);
            System.out.println("Registros validos: " + totalValidos);
            System.out.println("Registros rechazados: " + totalRechazos);
            System.out.printf("Promedio general: $%.2f%n", promGeneral);
            System.out.printf("Mayor valor: $%.2f%n", maxGeneral);
            System.out.printf("Menor valor: $%.2f%n", minGeneral);
            System.out.printf("Baja: %d (%.1f%%)%n", totalBaj, (totalBaj * 100.0) / base);
            System.out.printf("Meta: %d (%.1f%%)%n", totalMet, (totalMet * 100.0) / base);
            System.out.printf("Alta: %d (%.1f%%)%n", totalAlt, (totalAlt * 100.0) / base);
            System.out.printf("Top:  %d (%.1f%%)%n", totalTop, (totalTop * 100.0) / base);
            System.out.println("Clasificacion final: " + clasificacionFinal);
            System.out.print("\nIngrese 'n' para procesar otro lote o 'x' para salir: ");
            controlCierre = sc.next().toLowerCase().charAt(0);
            while (controlCierre != 'n' && controlCierre != 'x') {
                System.out.print("Opcion invalida. Ingrese 'n' (nuevo lote) o 'x' (salir): ");
                controlCierre = sc.next().toLowerCase().charAt(0);
            }

        } while (controlCierre == 'n');

        System.out.println("\nSistema de control de ventas comerciales cerrado. Hasta pronto.");
        sc.close();
    }
}


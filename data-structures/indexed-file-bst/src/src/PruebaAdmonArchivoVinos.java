package src;

import java.util.Scanner;

public class PruebaAdmonArchivoVinos {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        AdmonArchivoVinos admon = new AdmonArchivoVinos();

        int opc, clave;
        float alcohol;
        String nombre, productor, pais;
        Vino vino;

        do {
            System.out.println("\nARCHIVO DE VINOS ADMINISTRADOS CON UN ABB");
            System.out.println("[1] - Alta");
            System.out.println("[2] - Consulta individual");
            System.out.println("[3] - Consulta general");
            System.out.println("[4] - Finalizar programa");
            System.out.print("¿Opción deseada? [1 - 4]: ");
            opc = leer.nextInt();

            switch (opc) {
                case 1:
                    System.out.println("\nALTA");
                    System.out.print("Ingrese la clave del vino: ");
                    clave = leer.nextInt();

                    if (!admon.buscarClave(clave)) {
                        leer.nextLine();
                        System.out.print("Nombre: ");
                        nombre = leer.nextLine();
                        if (nombre.length() > 38) {
                            nombre = nombre.substring(0, 38);
                        }

                        System.out.print("Productor: ");
                        productor = leer.nextLine();
                        if (productor.length() > 15) {
                            productor = productor.substring(0, 15);
                        }

                        System.out.print("Grado de alcohol [%]: ");
                        alcohol = leer.nextFloat();
                        leer.nextLine(); // Limpiar

                        System.out.print("País de origen: ");
                        pais = leer.nextLine();
                        if (pais.length() > 13) {
                            pais = pais.substring(0, 13);
                        }
                        
                        vino = new Vino(clave, nombre, productor, alcohol, pais);
                        admon.alta(vino);
                        System.out.print("\nEl Vino fue dado de alta con éxito");
                    } else {
                        System.out.print("\nYa existe vino con esa clave");
                        leer.nextLine();
                    }

                    leer.nextLine();
                    break;
                case 2:
                    System.out.println("\nCONSULTA INDIVIDUAL");
                    System.out.print("Ingrese la clave del vino: ");
                    clave = leer.nextInt();
                    vino = admon.buscarVino(clave);

                    if (vino != null) {
                        System.out.printf("\nNombre: %s", vino.getNombre());
                        System.out.printf("\nProductor: %s", vino.getProductor());
                        System.out.printf("\nGrado de alcohol: %.2f", vino.getAlcohol());
                        System.out.printf("\nPaís de origen: %s", vino.getPais());
                    } else {
                        System.out.print("\nNo existe ningún vino con esa clave");
                    }

                    leer.nextLine();
                    leer.nextLine();
                    break;
                case 3:
                    System.out.println("\nCONSULTA GENERAL");
                    admon.consultaGeneral();

                    leer.nextLine();
                    leer.nextLine();
                    break;
                case 4:
                    System.out.print("\nCatálago de Vinos");
                    System.out.print("\nIntegrantes:");
                    System.out.print("\nMACÍAS GÓMEZ ÁNGEL ERDENE");
                    System.out.print("\nMORENO SANTANA PAVEL ALEXIS");
                    System.out.print("\nPONCE VARGAS HECTOR ALEJANDRO");
                    System.out.print("\nFecha: 29 de noviembre del 2024");
                    System.out.println("\nFinalizando programa...");
                    break;
                default:
                    System.out.print("\nOpción no válida");
                    leer.nextLine();
            }
        } while (opc != 4);
    }
}

package src;

import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class AdmonArchivoVinos {

    private RandomAccessFile raf;
    private final int TAM_REGISTRO;
    private TdaABB abb;

    public AdmonArchivoVinos() {
        raf = null;
        TAM_REGISTRO = 80;
        abb = new TdaABB();
        subirIndice();
    }

    public void alta(Vino vino) {
        long tamArchivo;
        long numRegistros;
        long direccion;

        try {
            raf = new RandomAccessFile("Vinos.dat", "rw");

            // Obtener el tamaño del archivo
            tamArchivo = raf.length();

            // Calcular la cantidad de registros que tiene el archivo
            if (tamArchivo % TAM_REGISTRO == 0) {
                numRegistros = tamArchivo / TAM_REGISTRO;
            } else {
                numRegistros = tamArchivo / TAM_REGISTRO + 1;
            }

            // Calculamos la dirección
            direccion = numRegistros * TAM_REGISTRO;

            // Enviar el apuntador L/E a esa dirección
            raf.seek(direccion);

            // Escribir los datos del libro en el archivo
            raf.writeInt(vino.getClave());
            raf.writeUTF(vino.getNombre());
            raf.writeUTF(vino.getProductor());
            raf.writeFloat(vino.getAlcohol());
            raf.writeUTF(vino.getPais());

            Indice indice = new Indice(vino.getClave(), direccion);
            abb.insertar(indice);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (raf != null) {
                    raf.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void consultaGeneral() {
        int cont = 0;

        try {
            raf = new RandomAccessFile("Vinos.dat", "r");
            while (true) {
                raf.seek(cont * TAM_REGISTRO);
                System.out.printf("Clave: %d\n", raf.readInt());
                System.out.printf("Nombre: %s\n", raf.readUTF());
                System.out.printf("Productor: %s\n", raf.readUTF());
                System.out.printf("Grado de alcohol: %.2f\n", raf.readFloat());
                System.out.printf("País de origen: %s\n", raf.readUTF());
                System.out.println("- - - - - - - - - - - - - - - - - - -");
                cont++;
            }
        } catch (FileNotFoundException e) {
            System.out.print("\nNo hay vinos que consultar");
        } catch (EOFException e) {

            System.out.print("\nFin de la consulta");
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (raf != null) {
                    raf.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean buscarClave(int clave) {
        if (abb.buscarNodo(clave) != null) {
            return true;
        } else {
            return false;
        }
    }

    public Vino buscarVino(int clave) {
        Vino vino;
        Nodo nodo = abb.buscarNodo(clave);

        if (nodo != null) {
            try {
                raf = new RandomAccessFile("Vinos.dat", "r");
                raf.seek(nodo.informacion.getDireccion());

                vino = new Vino(raf.readInt(), raf.readUTF(), raf.readUTF(), raf.readFloat(), raf.readUTF());
                return vino;
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            } finally {
                try {
                    if (raf != null) {
                        raf.close();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    return null;
                }
            }
        } else {
            return null;
        }
    }

    private void subirIndice() {
        int cont = 0;
        long direccion;

        try {
            raf = new RandomAccessFile("Vinos.dat", "r");
            while (true) {
                direccion = cont * TAM_REGISTRO;
                raf.seek(direccion);
                Indice indice = new Indice(raf.readInt(), direccion);
                abb.insertar(indice);
                cont++;
            }
        } catch (FileNotFoundException e) {
        } catch (EOFException e) {
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (raf != null) {
                    raf.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

}

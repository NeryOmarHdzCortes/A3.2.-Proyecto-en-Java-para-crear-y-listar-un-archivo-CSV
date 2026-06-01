package inventario.de.productos;

import java.io.*;
import java.util.ArrayList;

public class ArchivoCSV {

    private final String archivo = "inventario.csv";

    public String guardarProducto(Producto p)
            throws IOException {
ArrayList<Producto> lista = listarProductos();

    for (Producto prod : lista) {

        if (prod.getId() == p.getId()) {

            return "Ya esta registrado este id";
        }
    }
        FileWriter fw = new FileWriter(archivo, true);

        PrintWriter pw = new PrintWriter(fw);

        pw.println(p.toString());

        pw.close();
        return "Producto guardado correctamente";
    }

    public ArrayList<Producto> listarProductos()
            throws IOException {

        ArrayList<Producto> lista =
                new ArrayList<>();

        File file = new File(archivo);

        if (!file.exists()) {
            return lista;
        }

        BufferedReader br =
                new BufferedReader(
                        new FileReader(file));

        String linea;

        while ((linea = br.readLine()) != null) {

            String datos[] =
                    linea.split(",");

            Producto p = new Producto(
                    Integer.parseInt(datos[0]),
                    datos[1],
                    Double.parseDouble(datos[2]),
                    Integer.parseInt(datos[3])
            );

            lista.add(p);
        }

        br.close();

        return lista;
    }
}
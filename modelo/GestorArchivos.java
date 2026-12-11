package modelo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

// Guarda y carga los datos en archivos de texto.
// productos.csv -> una línea por producto: codigo;nombre;precio
// ventas.csv    -> 7 líneas, una por día (lunes a domingo)
public class GestorArchivos {

    public static final String ARCHIVO_PRODUCTOS = "productos.csv";
    public static final String ARCHIVO_VENTAS = "ventas.csv";

    // Devuelve true si se guardó bien y false si hubo algún problema
    public boolean guardarProductos(ArrayList<Articulo> productos) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_PRODUCTOS, StandardCharsets.UTF_8))) {
            for (Articulo a : productos) {
                pw.println(a.getCodigo() + ";" + a.getNombre() + ";" + a.getPrecio());
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    // Devuelve la lista, o null si el archivo no se pudo leer
    public ArrayList<Articulo> cargarProductos() {
        ArrayList<Articulo> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO_PRODUCTOS, StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().equals("")) {
                    continue;
                }
                String[] partes = linea.split(";");
                int codigo = Integer.parseInt(partes[0].trim());
                String nombre = partes[1];
                double precio = Double.parseDouble(partes[2].trim());
                lista.add(new Articulo(nombre, precio, codigo));
            }
            return lista;
        } catch (Exception e) {
            return null;
        }
    }

    public boolean guardarVentas(double[] ventas) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_VENTAS, StandardCharsets.UTF_8))) {
            for (double v : ventas) {
                pw.println(v);
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    // Devuelve los 7 valores, o null si el archivo no se pudo leer
    public double[] cargarVentas() {
        double[] ventas = new double[7];
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO_VENTAS, StandardCharsets.UTF_8))) {
            for (int i = 0; i < 7; i++) {
                ventas[i] = Double.parseDouble(br.readLine().trim());
            }
            return ventas;
        } catch (Exception e) {
            return null;
        }
    }
}
